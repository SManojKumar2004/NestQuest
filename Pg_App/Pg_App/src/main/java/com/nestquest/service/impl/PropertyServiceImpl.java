package com.nestquest.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.nestquest.dto.AmenityDto;
import com.nestquest.dto.BedDto;
import com.nestquest.dto.CloudinaryResponse;
import com.nestquest.dto.PropertyImageDto;
import com.nestquest.dto.PropertyResponseDto;
import com.nestquest.dto.RoomDto;
import com.nestquest.entity.Amenity;
import com.nestquest.entity.Bed;
import com.nestquest.entity.Property;
import com.nestquest.entity.PropertyImage;
import com.nestquest.entity.Room;
import com.nestquest.enums.BedStatus;
import com.nestquest.enums.RoomStatus;
import com.nestquest.exception.AppException;
import com.nestquest.repository.AmenityRepository;
import com.nestquest.repository.BedRepository;
import com.nestquest.repository.PropertyImageRepository;
import com.nestquest.repository.PropertyRepository;
import com.nestquest.repository.RoomRepository;
import com.nestquest.request.BedRequest;
import com.nestquest.request.PropertyCreateRequest;
import com.nestquest.request.RoomRequest;
import com.nestquest.service.CloudService;
import com.nestquest.service.PropertyService;

import jakarta.transaction.Transactional;

@Service
public class PropertyServiceImpl implements PropertyService {

	@Autowired
	private ModelMapper mapper;

	@Autowired
	private PropertyRepository prepo;

	@Autowired
	private RoomRepository rrepo;

	@Autowired
	private AmenityRepository arepo;

	@Autowired
	private BedRepository brepo;

	@Autowired
	private PropertyImageRepository pimagerepo;

	@Autowired
	private CloudService cloudinaryService;

	@Override
	@Transactional
	public PropertyResponseDto addProperty(PropertyCreateRequest request, List<MultipartFile> images) {

		Property property = new Property();
		property.setName(request.getName());
		property.setCity(request.getCity());
		property.setStatus(request.getStatus());

		property = prepo.save(property);

		PropertyResponseDto dto = mapper.map(property, PropertyResponseDto.class);

		if (request.getAmenities() != null && !request.getAmenities().isEmpty()) {

			Set<Amenity> amenities = request.getAmenities().stream().filter(name -> name != null && !name.isBlank())
					.map(String::trim).distinct().map(name -> arepo.findByNameIgnoreCase(name).orElseGet(() -> {
						Amenity amenity = new Amenity();
						amenity.setName(name);
						return arepo.save(amenity);
					})).collect(Collectors.toSet());

			property.setAmenities(amenities);

			dto.setAdto(amenities.stream().map(amenity -> mapper.map(amenity, AmenityDto.class)).toList());

			property = prepo.save(property);
		}

		if (images != null && !images.isEmpty()) {

			List<PropertyImage> propertyImages = new ArrayList<>();

			for (MultipartFile image : images) {

				if (image == null || image.isEmpty()) {
					continue;
				}

				try {
					CloudinaryResponse response = cloudinaryService.uploadImage(image);

					PropertyImage propertyImage = new PropertyImage();
					propertyImage.setImageUrl(response.getImageUrl());
					propertyImage.setImagePublicId(response.getImageId());
					propertyImage.setProperty(property);

					propertyImages.add(propertyImage);

				} catch (Exception e) {
					throw new RuntimeException("Failed to upload property image", e);
				}
			}

			if (!propertyImages.isEmpty()) {

				List<PropertyImage> savedImages = pimagerepo.saveAll(propertyImages);

				dto.setPdto(savedImages.stream().map(image -> mapper.map(image, PropertyImageDto.class)).toList());
			}
		}

		List<RoomDto> roomDtos = new ArrayList<>();

		if (request.getRooms() != null && !request.getRooms().isEmpty()) {

			for (RoomRequest roomRequest : request.getRooms()) {

				Room room = new Room();
				room.setRoomNumber(roomRequest.getRoomNumber());
				room.setRentPerMonth(roomRequest.getRentPerMonth());
				room.setStatus(RoomStatus.AVAILABLE);
				room.setProperty(property);

				room = rrepo.save(room);

				RoomDto roomDto = mapper.map(room, RoomDto.class);

				List<BedDto> bedDtos = new ArrayList<>();

				if (roomRequest.getBeds() != null && !roomRequest.getBeds().isEmpty()) {

					List<Bed> beds = new ArrayList<>();

					for (BedRequest bedRequest : roomRequest.getBeds()) {

						Bed bed = new Bed();
						bed.setBedLabel(bedRequest.getBedLabel());
						bed.setStatus(BedStatus.AVAILABLE);
						bed.setRoom(room);

						beds.add(bed);
					}

					List<Bed> savedBeds = brepo.saveAll(beds);

					for (Bed bed : savedBeds) {
						bedDtos.add(mapper.map(bed, BedDto.class));
					}
				}

				roomDto.setBdto(bedDtos);
				roomDtos.add(roomDto);
			}
		}

		dto.setRdto(roomDtos);

		return dto;
	}

	private PropertyResponseDto convertToDto(Property property) {

		PropertyResponseDto dto = mapper.map(property, PropertyResponseDto.class);

		if (property.getAmenities() != null) {

			List<AmenityDto> amenities = property.getAmenities().stream()
					.map(amenity -> mapper.map(amenity, AmenityDto.class)).toList();

			dto.setAdto(amenities);
		}

		if (property.getImages() != null) {

			List<PropertyImageDto> images = property.getImages().stream()
					.map(image -> mapper.map(image, PropertyImageDto.class)).toList();

			dto.setPdto(images);
		}

		List<RoomDto> roomDtos = new ArrayList<>();

		if (property.getRooms() != null) {

			for (Room room : property.getRooms()) {

				RoomDto roomDto = mapper.map(room, RoomDto.class);

				List<BedDto> bedDtos = new ArrayList<>();

				if (room.getBeds() != null) {

					for (Bed bed : room.getBeds()) {
						bedDtos.add(mapper.map(bed, BedDto.class));
					}
				}

				roomDto.setBdto(bedDtos);
				roomDtos.add(roomDto);
			}
		}

		dto.setRdto(roomDtos);

		return dto;
	}

	@Override
	@Transactional
	public List<PropertyResponseDto> getAllProperties() {

		List<Property> properties = prepo.findAll();

		return properties.stream().map(this::convertToDto).toList();
	}

	@Override
	@Transactional
	public PropertyResponseDto getProperty(Integer propertyId) {

		Property property = prepo.findById(propertyId)
				.orElseThrow(() -> new AppException("Property not found", HttpStatus.NOT_FOUND));

		return convertToDto(property);
	}

	@Override
	@Transactional
	public void deleteById(Integer propertyId) {

		Property property = prepo.findById(propertyId)
				.orElseThrow(() -> new AppException("Property not found", HttpStatus.NOT_FOUND));

		prepo.delete(property);
	}

	@Override
	@Transactional
	public PropertyResponseDto updateProperty(Integer propertyId, PropertyCreateRequest request) {

		Property property = prepo.findById(propertyId)
				.orElseThrow(() -> new AppException("Property not found", HttpStatus.NOT_FOUND));

		property.setName(request.getName());
		property.setCity(request.getCity());
		property.setStatus(request.getStatus());

		property = prepo.save(property);

		return convertToDto(property);
	}
}
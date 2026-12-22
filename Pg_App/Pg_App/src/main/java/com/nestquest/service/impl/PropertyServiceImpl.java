package com.nestquest.service.impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.nestquest.dto.PropertyResponseDto;
import com.nestquest.entity.Property;
import com.nestquest.exception.AppException;
import com.nestquest.repository.PropertyRepository;
import com.nestquest.request.PropertyCreateRequest;
import com.nestquest.service.PropertyService;

@Service
public class PropertyServiceImpl implements PropertyService {
	
	@Autowired
	private ModelMapper mapper;
	
	@Autowired
	private PropertyRepository prepo;

	@Override
	public PropertyResponseDto addProperty(PropertyCreateRequest request) {
		  Property p= mapper.map(request, Property.class);
		  p= prepo.save(p);
		  
		return mapper.map(p, PropertyResponseDto.class);
	}

	@Override
	public List<PropertyResponseDto> getAllProperties() {
		List<Property> p = prepo.findAll();
		List<PropertyResponseDto> dto = p.stream()
                                         .map(property -> mapper.map(property, PropertyResponseDto.class)).toList();	
		
		return dto ;
	}

	@Override
	public PropertyResponseDto getProperty(Integer propertyId) {
		
		Property p=  prepo.findById(propertyId).orElseThrow(()-> new AppException("Property not found", HttpStatus.NOT_FOUND));
		
		return  mapper.map(p, PropertyResponseDto.class);
		
	}

	@Override
	public void deleteById(Integer propertyId) {
		prepo.deleteById(propertyId);	
	}

	@Override
	public PropertyResponseDto updateProperty(Integer propertyId, PropertyCreateRequest request) {
		Property p=  prepo.findById(propertyId).orElseThrow(()-> new AppException("Property not found", HttpStatus.NOT_FOUND));
		p.setName(request.getName());
		p.setCity(request.getCity());
		p.setStatus(request.getStatus());
		p=prepo.save(p);
		return mapper.map(p, PropertyResponseDto.class);
	}

}

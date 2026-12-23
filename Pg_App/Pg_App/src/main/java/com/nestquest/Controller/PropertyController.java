package com.nestquest.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.nestquest.dto.PropertyResponseDto;
import com.nestquest.request.PropertyCreateRequest;
import com.nestquest.response.ApiResponse;
import com.nestquest.service.PropertyService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/user")
public class PropertyController {

	@Autowired
	private PropertyService pservice;
	
	
	//ADD A PROPERTY

	@PostMapping(value = "/add", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	   public ResponseEntity<?> addProperty(@Valid @RequestPart("property") PropertyCreateRequest request,
			                                @RequestPart(value = "images", required = false) List<MultipartFile> images) {
		PropertyResponseDto response = pservice.addProperty(request, images);
		return ResponseEntity.ok(new ApiResponse("Property added successfully", response, HttpStatus.CREATED));
	}

	
	
	// GET ALL PROPERTIES
	
	@GetMapping("/get")
	public ResponseEntity<?> getAllProperties() {
		return ResponseEntity.ok(new ApiResponse("Property List", pservice.getAllProperties(), HttpStatus.CREATED));
	}

	
	
	
	//GET A PROPERTY BY ID
	
	@GetMapping("/get/{propertyId}")
	public ResponseEntity<?> getProperty(@Valid @PathVariable Integer propertyId) {
		return ResponseEntity
				.ok(new ApiResponse("Property Detailes", pservice.getProperty(propertyId), HttpStatus.CREATED));
	}
	
	
	//DELETE PROPERTY BY ID

	@DeleteMapping("/delete/{propertyId}")
	public ResponseEntity<?> deleteProperty(@Valid @PathVariable Integer propertyId) {
		pservice.deleteById(propertyId);
		return ResponseEntity.ok(new ApiResponse("Property deleted successfully", null, HttpStatus.CREATED));
	}
	
	
	//UPDATE A PROPERTY

	@PutMapping("/update/{propertyId}")
	public ResponseEntity<?> updateProperty(@Valid @RequestBody PropertyCreateRequest request,
			@PathVariable Integer propertyId) {
		PropertyResponseDto dto = pservice.updateProperty(propertyId, request);
		ApiResponse response = new ApiResponse<>("Property updated", dto, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

}

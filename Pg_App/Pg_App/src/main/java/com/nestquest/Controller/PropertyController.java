package com.nestquest.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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

	@PostMapping("/add")
	public ResponseEntity<?> addProperty(@Valid @RequestBody PropertyCreateRequest request) {
		return ResponseEntity
				.ok(new ApiResponse("Property added successfully", pservice.addProperty(request), HttpStatus.CREATED));
	}

	@GetMapping("/get")
	public ResponseEntity<?> getAllProperties() {
		return ResponseEntity.ok(new ApiResponse("Property List", pservice.getAllProperties(), HttpStatus.CREATED));
	}

	@GetMapping("/get/{propertyId}")
	public ResponseEntity<?> getProperty(@Valid @PathVariable Integer propertyId) {
		return ResponseEntity
				.ok(new ApiResponse("Property Detailes", pservice.getProperty(propertyId), HttpStatus.CREATED));
	}

	@DeleteMapping("/delete/{propertyId}")
	public ResponseEntity<?> deleteProperty(@Valid @PathVariable Integer propertyId) {
		pservice.deleteById(propertyId);
		return ResponseEntity.ok(new ApiResponse("Property deleted successfully", null, HttpStatus.CREATED));
	}

	@PutMapping("/update/{propertyId}")
	public ResponseEntity<?> updateProperty(@Valid @RequestBody PropertyCreateRequest request,@PathVariable Integer propertyId) {
		PropertyResponseDto dto = pservice.updateProperty(propertyId, request);
		ApiResponse response = new ApiResponse<>("Property updated", dto, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

}

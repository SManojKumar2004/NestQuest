package com.nestquest.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nestquest.request.PropertyCreateRequest;
import com.nestquest.response.ApiResponse;
import com.nestquest.service.PropertyService;

@RestController
@RequestMapping("/user")
public class PropertyController {
	
	@Autowired
	private PropertyService pservice;
	
	@PostMapping("/add")
	public ResponseEntity<?> addProperty(@RequestBody PropertyCreateRequest request){
		return ResponseEntity.ok(new ApiResponse("Property added successfully", pservice.addProperty(request),HttpStatus.CREATED));
	}
	

}

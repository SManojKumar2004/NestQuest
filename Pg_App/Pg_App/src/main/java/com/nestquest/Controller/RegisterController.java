package com.nestquest.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nestquest.dto.UserLoginDto;
import com.nestquest.dto.UserRegisterDto;
import com.nestquest.request.LoginRequest;
import com.nestquest.request.RegisterRequest;
import com.nestquest.response.ApiResponse;
import com.nestquest.service.impl.CloudServiceImpl;
import com.nestquest.service.impl.UserServiceImpl;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class RegisterController {

	@Autowired
	private UserServiceImpl uservice;

	@Autowired
	private CloudServiceImpl cservice;

	@PostMapping("/register")
	public ResponseEntity<?> registerTenant(@Valid @RequestBody RegisterRequest request) {
		UserRegisterDto response = uservice.signUp(request);
		return ResponseEntity.ok().body(new ApiResponse("User Registered successfully", response, HttpStatus.CREATED));

	}

	@PostMapping("/login")
	public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {
		UserLoginDto response = uservice.login(request);
		return ResponseEntity.ok().body(new ApiResponse("Login success", response, HttpStatus.OK));

	}

}

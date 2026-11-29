package com.nestquest.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nestquest.dto.LoginRequest;
import com.nestquest.dto.LoginResponse;
import com.nestquest.dto.RegisterRequest;
import com.nestquest.dto.RegisterResponse;
import com.nestquest.service.UserRegisterService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class RegisterController {
	
	@Autowired
	private UserRegisterService uservice;

	 @PostMapping("/register")
	    public ResponseEntity<?> registerTenant(@Valid @RequestBody RegisterRequest request) {
	        try {
	            RegisterResponse response = uservice.registerTenant(request);
	            return new ResponseEntity<>(response, HttpStatus.CREATED);
	        } catch (Exception e) {
	            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
	        }
	    }
	 
	 @PostMapping("/login")
	    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {
	        try {
	            LoginResponse response = uservice.login(request);
	            return new ResponseEntity<>(response, HttpStatus.OK);
	        } catch (Exception e) {
	            return new ResponseEntity<>(e.getMessage(), HttpStatus.UNAUTHORIZED);
	        }
	    }
	
	
	
	

}

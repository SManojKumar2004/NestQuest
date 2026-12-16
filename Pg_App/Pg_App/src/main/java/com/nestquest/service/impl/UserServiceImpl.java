package com.nestquest.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.nestquest.config.JwtUtility;
import com.nestquest.dto.UserLoginDto;
import com.nestquest.dto.UserRegisterDto;
import com.nestquest.entity.User;
import com.nestquest.enums.Role;
import com.nestquest.exception.AppException;
import com.nestquest.repository.UserRepository;
import com.nestquest.request.LoginRequest;
import com.nestquest.request.RegisterRequest;
import com.nestquest.service.UserService;

@Service
public class UserServiceImpl implements UserService{

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private JwtUtility jwtUtil;

	public UserRegisterDto signUp(RegisterRequest request) {
		if (userRepository.existsByEmail(request.getEmail())) {
			throw new AppException("Email already exists", HttpStatus.BAD_REQUEST);
		}
		User newUser = new User();
		newUser.setName(request.getName());
		newUser.setEmail(request.getEmail());
		newUser.setPhone(request.getPhone());
		newUser.setPassword(passwordEncoder.encode(request.getPassword()));
		newUser.setRole(request.getRole());
		newUser.setIsActive(true);

		User savedUser = userRepository.save(newUser);
		return new UserRegisterDto("Tenant registered successfully!", savedUser.getUserId(), savedUser.getEmail());
	}

	public UserLoginDto login(LoginRequest request) {
		User user = userRepository.findByEmail(request.getEmail())
				.orElseThrow(() -> new AppException("Invalid email or password",HttpStatus.BAD_REQUEST));
		
		if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
			throw new AppException("Invalid email or password", HttpStatus.FORBIDDEN);
		}
		
		if (user.getIsActive() != null && !user.getIsActive()) {
			throw new AppException("Account is deactivated. Please contact Admin.", HttpStatus.UNAUTHORIZED);
		}
		
		String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name());
		return new UserLoginDto(token, user.getRole().name(), user.getName(), "Login Successful!");
	}

}

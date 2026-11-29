package com.nestquest.service;

import com.nestquest.config.JwtUtility;
import com.nestquest.dto.LoginRequest;
import com.nestquest.dto.LoginResponse;
import com.nestquest.dto.RegisterRequest;
import com.nestquest.dto.RegisterResponse;
import com.nestquest.entity.User;
import com.nestquest.enums.Role;
import com.nestquest.repository.UserRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserRegisterService {

  
	@Autowired
    private UserRepository userRepository;
	
	@Autowired
    private  PasswordEncoder passwordEncoder;
	
	@Autowired
    private JwtUtility jwtUtil;

   
    // 1. REGISTRATION METHOD
    public RegisterResponse registerTenant(RegisterRequest request) {
        // Check if email already exists
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email is already registered!");
        }

        // Create new user
        User newUser = new User();
        newUser.setName(request.getName());
        newUser.setEmail(request.getEmail());
        newUser.setPhone(request.getPhone());
        
        // Hash the password before saving
        newUser.setPassword(passwordEncoder.encode(request.getPassword()));
        
        // Set default role and status
        newUser.setRole(Role.CUSTOMER); 
        newUser.setIsActive(true); 

        // Save to database
        User savedUser = userRepository.save(newUser);

        // Return response
        return new RegisterResponse(
                "Tenant registered successfully!",
                savedUser.getUserId(),
                savedUser.getEmail()
        );
    }

   
    // 2. LOGIN METHOD
    public LoginResponse login(LoginRequest request) {
        // 1. Find user by email
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));

        // 2. Verify password (Compare raw password with hashed password)
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }

        // 3. Check if the account is active
        if (user.getIsActive() != null && !user.getIsActive()) {
            throw new RuntimeException("Account is deactivated. Please contact Admin.");
        }

        // 4. Generate JWT Token
        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name());

        // 5. Return Login Response (Token, Role, Name, Message)
        return new LoginResponse(
                token,
                user.getRole().name(),
                user.getName(),
                "Login Successful!"
        );
    }
}
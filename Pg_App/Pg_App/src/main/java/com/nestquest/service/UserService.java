package com.nestquest.service;

import com.nestquest.dto.UserLoginDto;
import com.nestquest.dto.UserRegisterDto;
import com.nestquest.request.LoginRequest;
import com.nestquest.request.RegisterRequest;

public interface UserService {
	
	public UserRegisterDto signUp(RegisterRequest request);
	
	public UserLoginDto login(LoginRequest request);

}

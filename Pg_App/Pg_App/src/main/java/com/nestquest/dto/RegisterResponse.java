package com.nestquest.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RegisterResponse {
	
	private String message;
	private Integer userId;
	private String email;

}

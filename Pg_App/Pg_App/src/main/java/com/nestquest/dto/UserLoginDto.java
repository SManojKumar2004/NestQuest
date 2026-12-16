package com.nestquest.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserLoginDto {
    private String token;
    private String role;
    private String name;
    private String message;
}
package com.nestquest.dto;

import com.nestquest.enums.PropertyStatus;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
public class PropertyResponseDto {
	
	private String name;
	private PropertyStatus status;

}

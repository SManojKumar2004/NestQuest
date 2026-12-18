package com.nestquest.request;

import com.nestquest.enums.PropertyStatus;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PropertyCreateRequest {
	
	@NotBlank(message="Property name is required")
	private String name;
	
	@NotBlank(message="City is required")
	private String city;
	

	private PropertyStatus status;
	
	

}

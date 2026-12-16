package com.nestquest.request;

import com.nestquest.enums.PropertyStatus;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PropertyCreateRequest {
	
	private String name;
	
	private String city;
	
	private PropertyStatus status;
	
	

}

package com.nestquest.dto;

import com.nestquest.enums.PropertyStatus;
import lombok.Data;

@Data
public class PropertyResponseDto {
	private Integer propertyId;
	private String name;
	private String city;
	private PropertyStatus status;

}

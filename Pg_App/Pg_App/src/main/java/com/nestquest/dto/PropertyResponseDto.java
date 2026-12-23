package com.nestquest.dto;

import java.util.List;

import com.nestquest.enums.PropertyStatus;
import lombok.Data;

@Data
public class PropertyResponseDto {
	private Integer propertyId;
	private String name;
	private String city;
	private PropertyStatus status;
	
	private List<RoomDto> rdto;
	
	private List<AmenityDto> adto;
	
	private List<PropertyImageDto> pdto;
	

}

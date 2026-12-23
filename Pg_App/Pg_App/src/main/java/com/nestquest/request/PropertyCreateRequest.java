package com.nestquest.request;

import java.util.List;

import com.nestquest.enums.PropertyStatus;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PropertyCreateRequest {

	@NotBlank(message = "Property name is required")
	private String name;

	@NotBlank(message = "City is required")
	private String city;

	private PropertyStatus status;


	private List<String> amenities;

	private List<RoomRequest> rooms;

}

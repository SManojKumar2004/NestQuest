package com.nestquest.service;

import com.nestquest.dto.PropertyResponseDto;
import com.nestquest.request.PropertyCreateRequest;

public interface PropertyService {
	
	public PropertyResponseDto  addProperty(PropertyCreateRequest request);

}

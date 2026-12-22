package com.nestquest.service;

import java.util.List;

import com.nestquest.dto.PropertyResponseDto;
import com.nestquest.request.PropertyCreateRequest;

public interface PropertyService {
	
	public PropertyResponseDto  addProperty(PropertyCreateRequest request);
	
	public List<PropertyResponseDto> getAllProperties();
	
	public PropertyResponseDto getProperty(Integer propertyId);

	public void deleteById(Integer propertyId);
	
	public PropertyResponseDto updateProperty(Integer propertyId, PropertyCreateRequest request);
}

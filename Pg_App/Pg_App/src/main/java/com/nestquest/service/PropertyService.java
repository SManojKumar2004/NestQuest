package com.nestquest.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.nestquest.dto.PropertyResponseDto;
import com.nestquest.request.PropertyCreateRequest;

public interface PropertyService {
	
	public PropertyResponseDto  addProperty(PropertyCreateRequest request, List<MultipartFile> images);
	
	public List<PropertyResponseDto> getAllProperties();
	
	public PropertyResponseDto getProperty(Integer propertyId);

	public void deleteById(Integer propertyId);
	
	public PropertyResponseDto updateProperty(Integer propertyId, PropertyCreateRequest request);
}

package com.nestquest.service.impl;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nestquest.dto.PropertyResponseDto;
import com.nestquest.entity.Property;
import com.nestquest.repository.PropertyRepository;
import com.nestquest.request.PropertyCreateRequest;
import com.nestquest.service.PropertyService;

@Service
public class PropertyServiceImpl implements PropertyService {
	
	@Autowired
	private ModelMapper mapper;
	
	@Autowired
	private PropertyRepository prepo;

	@Override
	public PropertyResponseDto addProperty(PropertyCreateRequest request) {
		  Property p= mapper.map(request, Property.class);
		  p= prepo.save(p);
		  
		return mapper.map(p, PropertyResponseDto.class);
	}

}

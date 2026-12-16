package com.nestquest.config;

import java.util.HashMap;
import java.util.Map;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.cloudinary.Cloudinary;

@Configuration
public class AppConfig {
	
	@Value("${cloudinary.cloud_name}")
	private String cloud_name;
	
	@Value("${cloudinary.api_key}")
	private String api_key;
	
	@Value("${cloudinary.api_secret}")
	private String api_secret;
	
	@Bean
	public ModelMapper mapper() {
		return new ModelMapper();
	}
	
	
	@Bean
	public Cloudinary cloudinary() {
		Map<Object, Object> config = new HashMap<>();
		config.put("cloud_name", cloud_name);
		config.put("api_key", api_key);
		config.put("api_secret", api_secret);
		return new Cloudinary(config);
	}

}

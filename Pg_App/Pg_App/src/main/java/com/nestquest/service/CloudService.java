package com.nestquest.service;

import org.springframework.web.multipart.MultipartFile;

import com.nestquest.dto.CloudinaryResponse;

public interface CloudService {

	public CloudinaryResponse uploadImage(MultipartFile image);
	public void deleteImage(String imageId);
}

package com.nestquest.service.impl;

import java.io.IOException;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.nestquest.dto.CloudinaryResponse;
import com.nestquest.exception.AppException;
import com.nestquest.service.CloudService;

@Service
public class CloudServiceImpl implements CloudService {

	@Autowired
	private Cloudinary cloud;
	
	@Override
	public CloudinaryResponse uploadImage(MultipartFile image) {
		
		CloudinaryResponse res = null;
		if(image!=null && !image.isEmpty()) {
			try {
				Map<Object, Object> response = cloud.uploader().upload(image.getBytes(), ObjectUtils.emptyMap());
				String imageUrl =(String) response.get("secure_url");
				String imageId = (String) response.get("public_id");
				res = new CloudinaryResponse(imageUrl, imageId);
				
			} catch (IOException e) {
				throw new AppException("Image is empty", HttpStatus.NOT_FOUND);
			}
		}
		else {
			throw new AppException("Invalid image", HttpStatus.BAD_REQUEST);
		}
		return res;
	}

	@Override
	public void deleteImage(String imageId) {
		if(imageId != null && !imageId.isEmpty()) {
			try {
				cloud.uploader().destroy(imageId, ObjectUtils.emptyMap());
			} catch (IOException e) {
				throw new AppException("Something went wrong",HttpStatus.EXPECTATION_FAILED);
			}
		}

	}

}

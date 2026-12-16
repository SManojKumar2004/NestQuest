package com.nestquest.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CloudinaryResponse {
	private String imageUrl;
	private String imageId;

}

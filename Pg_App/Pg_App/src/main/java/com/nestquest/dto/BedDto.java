package com.nestquest.dto;

import com.nestquest.enums.BedStatus;

import lombok.Data;


@Data
public class BedDto {
	
	private String bedLabel;
	
	private BedStatus status;

}

package com.nestquest.dto;

import java.math.BigDecimal;
import java.util.List;

import com.nestquest.enums.RoomStatus;

import lombok.Data;

@Data
public class RoomDto {
	
	private String roomNumber;
	
	private BigDecimal rentPerMonth;
	
	private RoomStatus status;
	
	private List<BedDto> bdto;

}

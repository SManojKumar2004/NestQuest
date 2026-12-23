package com.nestquest.request;

import java.math.BigDecimal;
import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class RoomRequest {

	@NotBlank(message="Room number cannot be null")
    private String roomNumber;
    
	@NotNull(message = "Rent is required")
	@Positive(message = "Rent must be greater than zero")
	private BigDecimal rentPerMonth;

	@Valid
    private List<BedRequest> beds;
}

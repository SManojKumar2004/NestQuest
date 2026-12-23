package com.nestquest.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class BedRequest {

    @NotBlank(message = "Bed label is required")
    @Size(max = 20, message = "Bed label cannot exceed 20 characters")
    private String bedLabel;
}
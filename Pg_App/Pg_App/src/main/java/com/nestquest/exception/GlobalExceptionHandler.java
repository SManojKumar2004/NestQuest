package com.nestquest.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.nestquest.response.ApiResponse;


@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(exception = AppException.class)
	public ResponseEntity<?> handleAppException(AppException exception) {
		ApiResponse response = new ApiResponse<>(exception.getMessage(), null, exception.httpStatus());
		return ResponseEntity.ok(response);

	}	
	
	@ExceptionHandler(exception=MethodArgumentNotValidException.class)
	public ResponseEntity<?> handleValidation (MethodArgumentNotValidException ex){
		Map<String,String> fieldErrors = new HashMap<>();
		ex.getBindingResult().getFieldErrors()
		                     .stream()
		                     .forEach(error -> fieldErrors.put(error.getField(), error.getDefaultMessage()));
		
		ApiResponse response = new ApiResponse<>("Validation Failed", fieldErrors, HttpStatus.BAD_REQUEST);
		return new ResponseEntity(response, HttpStatus.BAD_REQUEST);
		
		
	}
}
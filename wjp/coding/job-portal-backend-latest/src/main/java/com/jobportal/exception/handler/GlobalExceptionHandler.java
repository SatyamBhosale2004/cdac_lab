package com.jobportal.exception.handler;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.jspecify.annotations.Nullable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.jobportal.custom.exceptions.AuthenticationException;
import com.jobportal.custom.exceptions.ResourceNotFoundException;
import com.jobportal.dtos.ApiResponse;

@RestControllerAdvice //declares a spring bean , containing 
public class GlobalExceptionHandler {
	//add exc handling method - ResourceNotFoundException
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<?> handleResourceNotFoundException(ResourceNotFoundException e)
	{
		System.out.println("in handle 404");
		return ResponseEntity.status(HttpStatus.NOT_FOUND) //SC 404
				.body(new ApiResponse("Failed", e.getMessage()));
	}
	//add exc handling method - AuthenticationException
		@ExceptionHandler(AuthenticationException.class)
		public ResponseEntity<?> handleAuthenticationException(AuthenticationException e)
		{
			System.out.println("in handle 401");
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED) //SC 401
					.body(new ApiResponse("Failed", e.getMessage()));
		}
		//add exc handling method - MethodArgumentNotValidException
				@ExceptionHandler(MethodArgumentNotValidException.class)
				public ResponseEntity<?> handleMethodArgumentNotValidException(MethodArgumentNotValidException e)
				{
					System.out.println("in handle 400 - P.L validation failure with @Valid @RequestBody");
					//1. Get List of rejected (failed) field errors 
					List<FieldError> fieldErrors=e.getFieldErrors();
					//2. Convert (map) List of fieldErrors to a Map<fieldName:String,erroMesg:String>
//					Map<String,String> errorMap=new HashMap<>();
//					fieldErrors.forEach(fieldErr -> errorMap.put(fieldErr.getField(), fieldErr.getDefaultMessage()));
					Map<String,  String> errorMap = fieldErrors.stream() //collection -> Stream<FiEldError>
					.collect(Collectors.toMap(FieldError::getField,FieldError::getDefaultMessage ));//Stream -> Map
					
					
					return ResponseEntity.status(HttpStatus.BAD_REQUEST) //SC 400
							.body(errorMap);
				}
		
				
				//add catch-all
		@ExceptionHandler(Exception.class)
		public ResponseEntity<?> handleException(Exception e)
		{
			System.out.println("in handle 500");
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR) //SC 500
					.body(new ApiResponse("Failed", e.getMessage()));
		}
		

}

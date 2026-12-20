package com.cdac.exception.handler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.cdac.dtos.ApiResponse;



@RestControllerAdvice //declares a spring bean , containing 
public class GlobalExceptionHandler {
	
	//add exc handling method - AuthenticationException
		@ExceptionHandler(AuthenticationException.class)
		public ResponseEntity<?> handleAuthenticationException(AuthenticationException e)
		{
			System.out.println("in handle 401");
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED) //SC 401
					.body(new ApiResponse("Failed", e.getMessage()));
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

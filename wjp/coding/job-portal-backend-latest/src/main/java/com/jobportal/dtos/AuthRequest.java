package com.jobportal.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record AuthRequest(
		@NotBlank (message ="Email is required and can't be blank")
		@Email (message = "Invalid Email format")
		String email,
		@Pattern(
		        regexp = "^(?=.*\\d)(?=.*[a-z])(?=.*[#@$*]).{5,300}$",
		        message = "Password must contain a digit, lowercase letter and special character"
		    )
		String password) {

}

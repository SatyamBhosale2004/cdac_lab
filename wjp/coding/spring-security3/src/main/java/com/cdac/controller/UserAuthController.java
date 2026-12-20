package com.cdac.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cdac.dtos.AuthRequest;
import com.cdac.service.UserAuthService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserAuthController {
	// dependency
	private final UserAuthService userAuthService;

	/*
	 * Desc - User login URL - http://host:port/users/signin Method - POST Eg .
	 * Candidate | Company | Admin Logs in Payload - email , password (Auth Request
	 * DTO) Success Resp -SC 200 Auth Resp DTO (user id ,name, email , role ,
	 * message, JWT) Failure Resp - SC 401 ApiResp DTO(status : failure , timestamp ,
	 * message)
	 */
	@PostMapping("/signin")
	public ResponseEntity<?> signIn(@RequestBody 
			@Valid AuthRequest request) {
		System.out.println("in sign in " + request);
		
			// invoke service layer method
			return ResponseEntity.
					ok(userAuthService.authenticate(request));//SC 200 auth resp
//		

	}

}

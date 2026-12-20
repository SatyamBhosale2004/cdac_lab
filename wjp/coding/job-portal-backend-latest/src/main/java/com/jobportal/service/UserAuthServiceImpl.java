package com.jobportal.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jobportal.custom.exceptions.AuthenticationException;
import com.jobportal.dtos.AuthRequest;
import com.jobportal.dtos.AuthResponse;
import com.jobportal.entities.LoginDetails;
import com.jobportal.entities.Role;
import com.jobportal.repository.LoginDetailsRepository;

import lombok.RequiredArgsConstructor;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class UserAuthServiceImpl implements UserAuthService {
	//dependency
	private final LoginDetailsRepository loginRepo;
	

	@Override
	public AuthResponse authenticate(AuthRequest request) {
		// invoke repo's method
		LoginDetails details=loginRepo.findByStatusTrueAndEmailAndPassword(request.email(), request.password()) //Optional
				.orElseThrow(() -> new AuthenticationException("User unavailable or Invalid Email or password !!!!"));
		//=> successful login 
		//Entity -> DTO (id ,String fullName,String email,Role role
		AuthResponse resp=new AuthResponse(details.getId(), details.getFullName(), details.getEmail(), details.getRole(), "Login Successful!");
		return resp;
	}

}

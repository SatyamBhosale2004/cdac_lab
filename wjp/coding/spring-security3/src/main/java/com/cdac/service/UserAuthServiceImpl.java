package com.cdac.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cdac.dtos.AuthRequest;
import com.cdac.dtos.AuthResponse;
import com.cdac.entities.LoginDetails;
import com.cdac.repository.LoginDetailsRepository;
import com.cdac.security.CustomUserDetails;
import com.cdac.security.JwtUtils;

import lombok.RequiredArgsConstructor;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class UserAuthServiceImpl implements UserAuthService {
	//dependency
	private final AuthenticationManager authenticationManager;
	//depcy
	private final JwtUtils jwtUtils;
	

	@Override
	public AuthResponse authenticate(AuthRequest request) {
		/*1. Create instance of UsernamePasswordAuthenticationToken (em,pwd)
		 * - implements Authentication interface
		 */
		UsernamePasswordAuthenticationToken token=new UsernamePasswordAuthenticationToken(request.email(), request.password());
		System.out.println("before authenticate "+token.isAuthenticated());//false
		/*
		 * 2. Invoke AuthenticationMagr's authenticate 
		 * API of AuthenticationManager
		 * public Authentication authenticate(Authentication req) throws AuthenticationException
		 * 
		 */
		Authentication fullyPopulatedAuthResp = authenticationManager.authenticate(token);
		//=> auth successful
		System.out.println("after authenticate "+fullyPopulatedAuthResp.isAuthenticated());//true
		System.out.println("principal "+fullyPopulatedAuthResp.getPrincipal().getClass());//customuserdetails
		System.out.println("credentials "+fullyPopulatedAuthResp.getCredentials());//null
		System.out.println("authorities "+fullyPopulatedAuthResp.getAuthorities());
		
		LoginDetails details=((CustomUserDetails)fullyPopulatedAuthResp.getPrincipal()).getDetails();
		
		AuthResponse resp=new AuthResponse(details.getId(), details.getFullName(), details.getEmail(), details.getRole(), jwtUtils.generateJwt(details));
		return resp;

	}

}

package com.cdac.service;

import java.util.List;

import com.cdac.entities.LoginDetails;

import jakarta.validation.Valid;

public interface UserService {
//add a method to get all available users
	List<LoginDetails> getAllUsers();

	
	String deleteUserDetailsById(Long userId);


	String signUpCandidate(@Valid LoginDetails details);
}

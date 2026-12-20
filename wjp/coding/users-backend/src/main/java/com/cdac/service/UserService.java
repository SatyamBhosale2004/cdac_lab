package com.cdac.service;

import java.util.List;

import com.cdac.entities.LoginDetails;

public interface UserService {
//get all available users
	List<LoginDetails> getAllAvailableUsers();

	String addNewUser(LoginDetails details);

	LoginDetails getUserDetailsById(Long userId);

	String updateUserDetails(Long userId, LoginDetails details);

	String deleteUserDetails(Long uid);
}

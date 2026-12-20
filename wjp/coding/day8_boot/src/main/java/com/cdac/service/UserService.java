package com.cdac.service;

import java.util.List;

import org.jspecify.annotations.Nullable;

import com.cdac.entities.LoginDetails;

public interface UserService {
//add a method to get all available users
	List<LoginDetails> getAllUsers();

	String deleteUserDetailsById(Long userId);
}

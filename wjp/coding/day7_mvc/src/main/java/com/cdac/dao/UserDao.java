package com.cdac.dao;

import java.util.List;

import com.cdac.entities.LoginDetails;

public interface UserDao {
//add a method to get all user's details
	List<LoginDetails> getAllUsers();
}

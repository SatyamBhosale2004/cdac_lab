package com.cdac.dao;

import java.util.List;

import com.cdac.dtos.UserDto;
import com.cdac.entities.User;
import com.cdac.entities.UserRole;

public interface UserDao {
	//add a mthod for usersignup
	String userSignUp(User newUser);
	
	//add method to get user details by user id 
	User getUserDetailsById(Long userId);
	//get all users details
	List<User> getAllUsers();
	
	User userSignIn(String email,String password);
	String deleteUserByEmail(String email);
	/*
	 * from db take only specific records then dto
	 * entity -> table
	 * dto -> view / data exchange format
	 * get user id fullname phone reg amt for all users unders specific role
	 */
	List<UserDto> getSelectedUserDetails(UserRole role);
	
	/*
	 * reduce reg amount of all users from specific role inp is role discount
	 */
	String applyDiscountInRegAmount(UserRole role,int discount);
}

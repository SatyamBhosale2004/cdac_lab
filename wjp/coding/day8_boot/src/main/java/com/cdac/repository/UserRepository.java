package com.cdac.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cdac.entities.LoginDetails;

public interface UserRepository extends JpaRepository<LoginDetails, Long> {
//add a method to get all user's details
//	List<LoginDetails> getAllUsers();
	//to get only available users status true- supp  derived query appraoch/methds
	List<LoginDetails> findByStatusTrue(); 
	//findby exist by deleteby 
}

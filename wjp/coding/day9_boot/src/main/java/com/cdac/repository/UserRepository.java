package com.cdac.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cdac.entities.LoginDetails;

public interface UserRepository extends JpaRepository<LoginDetails,Long>{
// to get all user's details - use inherited method - List<T> findAll()
	//to get only available users - status-true - supports derived query methods
	List<LoginDetails> findByStatusTrue();
	//derived query - exisitsBy
	boolean existsByEmail(String email); 
}

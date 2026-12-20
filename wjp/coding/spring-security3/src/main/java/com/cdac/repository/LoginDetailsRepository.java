package com.cdac.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cdac.entities.LoginDetails;


public interface LoginDetailsRepository extends JpaRepository<LoginDetails,Long> {
//get user by username(email)
	Optional<LoginDetails>  findByEmail(String email);
}

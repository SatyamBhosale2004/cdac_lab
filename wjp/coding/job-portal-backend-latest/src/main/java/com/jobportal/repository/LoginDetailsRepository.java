package com.jobportal.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jobportal.entities.LoginDetails;

public interface LoginDetailsRepository extends JpaRepository<LoginDetails,Long> {
//get all available users - using inherited API | derived query | custom query
	List<LoginDetails> findByStatusTrue();
	//sign in - inherited API | derived query | custom query
	Optional<LoginDetails>  findByStatusTrueAndEmailAndPassword(String em, String pass);
	boolean existsByEmail(String email);
}

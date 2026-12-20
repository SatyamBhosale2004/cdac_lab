package com.cdac.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cdac.entities.LoginDetails;

public interface LoginDetailsRepository extends JpaRepository<LoginDetails,Long> {
//get all available users - using inherited API | derived query | custom query
	List<LoginDetails> findByStatusTrue();
}

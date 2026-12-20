package com.jobportal.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jobportal.entities.Candidate;

public interface CandidateRepository extends JpaRepository<Candidate,Long> {
	//add a derived finder method to get candidate by id & availability
		Optional<Candidate> findByIdAndStatusTrue(Long cnadidateId);

		boolean existsByPhone(String phone);
}

package com.cdac.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/job-applications")
public class JobApplicationController {

	// authentication required + ROLE_CANDIDATE
	@PostMapping
	public ResponseEntity<String> applyToJob() {
		return ResponseEntity.ok("Candidate applied for the job");
	}
	

}

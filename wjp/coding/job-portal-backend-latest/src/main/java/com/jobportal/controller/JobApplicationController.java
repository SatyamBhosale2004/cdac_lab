package com.jobportal.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jobportal.dtos.JobApplicationRequest;
import com.jobportal.service.JobApplicationService;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/job-applications")
@RequiredArgsConstructor
@Slf4j
public class JobApplicationController {
	private final JobApplicationService applicationService;
	/*
	 * Desc - Apply for Job (ROLE_CANDIDATE)
	 * URI - /job-applications
	 * Method - POST
	 * Payload - JSON (job id , candidadte id , cover letter)
	 * Success Resp - Api resp DTO (success)
	 * Failed Resp - Api resp DTO (Failed)
	 */
	@PostMapping
	@Operation(description = "Apply for Job ")
	public ResponseEntity<?> applyForJob(@RequestBody @Valid JobApplicationRequest request) {
		log.info("job application "+request);
		return ResponseEntity.status(HttpStatus.CREATED) //SC 201
				.body(applicationService.applyForJob(request));
	}
	

}

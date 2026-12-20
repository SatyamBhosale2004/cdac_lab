package com.jobportal.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jobportal.custom.exceptions.ResourceConflictDetectedException;
import com.jobportal.custom.exceptions.ResourceNotFoundException;
import com.jobportal.dtos.ApiResponse;
import com.jobportal.dtos.JobApplicationRequest;
import com.jobportal.entities.Candidate;
import com.jobportal.entities.Job;
import com.jobportal.entities.JobApplication;
import com.jobportal.entities.JobStatus;
import com.jobportal.repository.CandidateRepository;
import com.jobportal.repository.JobApplicationRepository;
import com.jobportal.repository.JobRepository;

import lombok.RequiredArgsConstructor;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class JobApplicationServiceImpl implements JobApplicationService {
	private final JobApplicationRepository jobApplicationRepository;
	private final JobRepository jobRepository;
	private final CandidateRepository candidateRepository;

	@Override
	@Transactional
	public ApiResponse applyForJob(JobApplicationRequest request) {
		// validate job - exists & available - derived finder
		Job job=jobRepository.findByIdAndStatus(request.jobId(), JobStatus.AVAILABLE)
				.orElseThrow(() -> new ResourceNotFoundException("Invalid Job Id or JOb un available"));
		//validate candidate - exists & available
		Candidate candidate=candidateRepository.findByIdAndStatusTrue(request.candidateId())
				.orElseThrow(() -> new ResourceNotFoundException("Invalid candidate id or candidate un available"));
		//validate for dup application 
		boolean exists=jobApplicationRepository.existsByApplicantIdAndAppliedJobId(request.candidateId(), request.jobId());
		if(exists) //conflicted detected 
			throw new ResourceConflictDetectedException("Dup job or applicant id !!!!");
		//establish associations 
		
		//create transient entity - job application
		JobApplication newApplication=new JobApplication(request.coverLetter());
		//Establish uni dir association JobApplication *----->1 Job
		newApplication.setAppliedJob(job);
		/*
		 * JobApplication *-----1 Candidate
		 */
		newApplication.setApplicant(candidate);
		//save the application
		jobApplicationRepository.save(newApplication);
		//return resp
		return new ApiResponse("Success", "Job applied successfully");
	}

}

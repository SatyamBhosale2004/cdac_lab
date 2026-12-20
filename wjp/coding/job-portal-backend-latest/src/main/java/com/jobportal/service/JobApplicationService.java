package com.jobportal.service;

import com.jobportal.dtos.ApiResponse;
import com.jobportal.dtos.ApiResponse;
import com.jobportal.dtos.JobApplicationRequest;

public interface JobApplicationService {
//apply for job
	ApiResponse applyForJob(JobApplicationRequest request);
}

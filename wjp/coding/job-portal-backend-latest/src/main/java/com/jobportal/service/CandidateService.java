package com.jobportal.service;

import com.jobportal.dtos.CandidateRegistrationDTO;
import com.jobportal.dtos.CandidateRegistrationResponseDTO;
import com.jobportal.dtos.CandidateResp;

public interface CandidateService {
//get candidate details by its id (for the candidate dashboard)
	CandidateResp getCandidateDetailsById(Long candidateId);
	CandidateRegistrationResponseDTO registerCandidate(
            CandidateRegistrationDTO request);
}

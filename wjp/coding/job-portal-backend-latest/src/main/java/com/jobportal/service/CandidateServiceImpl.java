package com.jobportal.service;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jobportal.custom.exceptions.ResourceAlreadyExistsException;
import com.jobportal.custom.exceptions.ResourceNotFoundException;
import com.jobportal.dtos.CandidateRegistrationDTO;
import com.jobportal.dtos.CandidateRegistrationResponseDTO;
import com.jobportal.dtos.CandidateResp;
import com.jobportal.dtos.LoginDetailsDTO;
import com.jobportal.entities.Candidate;
import com.jobportal.entities.LoginDetails;
import com.jobportal.entities.Role;
import com.jobportal.repository.CandidateRepository;
import com.jobportal.repository.LoginDetailsRepository;

import lombok.RequiredArgsConstructor;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class CandidateServiceImpl implements CandidateService {
	//dependency
	private final CandidateRepository candidateRepository;
	private final LoginDetailsRepository loginDetailsRepository;
	private final ModelMapper mapper;

	@Override
	public CandidateResp getCandidateDetailsById(Long candidateId) {
		//inherited method
		Candidate candidate=candidateRepository.findById(candidateId)
				.orElseThrow(() -> new ResourceNotFoundException("Invalid candidate ID !!!!"));
		//map entity -> dto : using ModelMapper
		return new CandidateResp(candidate.getPhone(), candidate.getTotalExperienceInYears(), candidate.getDob(), candidate.getLinkedinUrl());
	}
	@Override
	@Transactional
	public CandidateRegistrationResponseDTO registerCandidate(
	        CandidateRegistrationDTO request) {

	    LoginDetailsDTO loginDTO = request.getLoginDetails();

	    // Check duplicate email
	    if (loginDetailsRepository.existsByEmail(loginDTO.getEmail())) {
	        throw new ResourceAlreadyExistsException(
	                "Email already registered");
	    }

	    // Check duplicate phone
	    if (candidateRepository.existsByPhone(request.getPhone())) {
	        throw new ResourceAlreadyExistsException(
	                "Phone already registered");
	    }

	    // Create LoginDetails entity
//	    LoginDetails login = new LoginDetails();
//
//	    login.setFullName(loginDTO.getFullName());
//	    login.setEmail(loginDTO.getEmail());
//	    //later apply password encoding
//	    login.setPassword(loginDTO.getPassword());
	    LoginDetails login = mapper.map(loginDTO, LoginDetails.class);
	    login.setRole(Role.ROLE_CANDIDATE);

	    // Create Candidate entity
//	    Candidate candidate = new Candidate();
//
//	    candidate.setPhone(request.getPhone());
//	    candidate.setTotalExperienceInYears(
//	            request.getTotalExperienceInYears());
//	    candidate.setHighestQualification(
//	            request.getHighestQualification());
//	    candidate.setDob(request.getDob());
//	    candidate.setAddress(request.getAddress());
//	    candidate.setLinkedinUrl(request.getLinkedinUrl());
	    Candidate candidate = mapper.map(request,Candidate.class);

	    // Establish association
	    candidate.setMyDetails(login);

	    // Cascade saves LoginDetails as well
	    Candidate savedCandidate = candidateRepository.save(candidate);

	    return new CandidateRegistrationResponseDTO(
	            savedCandidate.getId(),
	            login.getFullName(),
	            login.getEmail(),
	            savedCandidate.getPhone(),
	            login.getRole().name(),
	            "Candidate registered successfully"
	    );
	}

}

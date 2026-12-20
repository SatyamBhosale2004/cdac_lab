package com.cdac.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cdac.custom.exceptions.ResourceNotFoundException;
import com.cdac.entities.LoginDetails;
import com.cdac.entities.Role;
import com.cdac.repository.UserRepository;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Service //declares a spring bean - B.L (@Component)
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
	



	//dependency
	//SC matches by data type
	private final UserRepository userRepository;

	

	@Override
	public List<LoginDetails> getAllUsers() {
		// TODO Auto-generated method stub
		return userRepository.findByStatusTrue();
	}



	@Override
	@Transactional//readOnly=false
	public String deleteUserDetailsById(Long userId) {
		// 1. find user details by id 
		LoginDetails userDetails=userRepository.findById(userId) //Optional<LoginDetails>
				.orElseThrow(() -> new ResourceNotFoundException("Invalid user id - details not found !!!"));//select
		//=> user found : PERSISTENT (exists in L1 cache and exists in DB)
		//setter 
		userDetails.setStatus(false);//modifying the state of the persistent entity
		return "Soft Deleted user details....";
	}
	/*
	 * When @Transactional method rets
	 * -> Spring supplied Tx manager checks for Runtime Exception
	 * -> yes -> failed -> tx.rollback() -> session.close()
	 * -> no -> success -> session.flush() -> DML - update -> session.close()
	 */
	
	@Override
	@Transactional//readonly is false
	public String signUpCandidate(LoginDetails details) {
		// TODO Auto-generated method stub
		//1 check for dup email - bl rule ->service layer
		if(userRepository.existsByEmail(details.getEmail()))
			throw new RuntimeException("EMail already exists");
		//=>disitnct email now
		//2 set role = candidate
		details.setRole(Role.ROLE_CANDIDATE);
		//3 save details like hibernate .persist()
		LoginDetails persistedDetails = userRepository.save(details); // i/p transient entity and o/p persistent entutty
		return "Candiadate sign up successfully";
	}

}

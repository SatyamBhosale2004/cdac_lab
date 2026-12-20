package com.cdac.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cdac.custom.exceptions.ResourceNotFoundException;
import com.cdac.entities.LoginDetails;
import com.cdac.repository.LoginDetailsRepository;

import lombok.RequiredArgsConstructor;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
	//dependency
		private final LoginDetailsRepository userRepo;

		
	@Override
	@Transactional
	public String addNewUser(LoginDetails details) {
		//add validations - dup email , phone
		LoginDetails savedUser = userRepo.save(details);
		return "New user registered with ID="+savedUser.getId();
	}

	
	@Override
	
	public List<LoginDetails> getAllAvailableUsers() {
		// TODO Auto-generated method stub
		return userRepo.findByStatusTrue();
	}


	@Override
	public LoginDetails getUserDetailsById(Long userId) {
		LoginDetails details=userRepo.findById(userId)
				.orElseThrow(() -> new ResourceNotFoundException("Invalid user id !!!!"));
		return details;
	}


	@Override
	@Transactional
	public String updateUserDetails(Long userId, LoginDetails details) {
		//1. get user details by id
		LoginDetails existingDetails = getUserDetailsById(userId);
		//2. => success - details found - existingDetails : PERSISTENT 
		//editable fields - reg amount , password , phone
		existingDetails.setPassword(details.getPassword());
		existingDetails.setRegAmount(details.getRegAmount());
		existingDetails.setPhone(details.getPhone());
		return "Updated user details ....";
	}//no exc -> tx.commit() -> DML - update -> session.close()


	@Override
	@Transactional
	public String deleteUserDetails(Long uid) {
		if(userRepo.existsById(uid))
		{
			userRepo.deleteById(uid);//marked for removal : REMOVED state
			return "User details deleted";
		}
		return "Invalid user id - user details not delted!!!!";
	} 
	
	
	
	
	
	
	

}

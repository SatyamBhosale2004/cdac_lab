package com.cdac.service;

import java.util.List; 

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cdac.custom.exceptions.ResourceNotFoundException;
import com.cdac.entities.LoginDetails;
import com.cdac.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service //declares a spring bean - B.L (@Component)
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
	//dependency
//	@Autowired //SC matches by data type
	private final UserRepository userRepository;

	@Override
	public List<LoginDetails> getAllUsers() {
		// TODO Auto-generated method stub
		return userRepository.findByStatusTrue();
	}

	@Override
	@Transactional//readOnly = false
	public String deleteUserDetailsById(Long userId) {
		// TODO Auto-generated method stub
		//1 find user det by id
		LoginDetails userDetails = userRepository.findById(userId)//returns optional of type lofin detIls
				.orElseThrow(()->new ResourceNotFoundException("invalid user id - details not found!"));//select q
		//- user found : persistent(exists in l1 and db
		//setter 
		userDetails.setStatus(false);//modifying the state of the persistent entity
		return "Soft deleted user details...";
	}
	/*
	 * When the tranascational one on class and method but method will override class since specific so read only false(readwrite
	 *  Spring supplied tx manager checks for runtime exception 
	 *  if yes its  a failure then rollback close()
	 *  if no its a success then flush->dml update dirty checking -> session.close()
	 *  
	 */
}

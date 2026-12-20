package com.cdac.security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cdac.entities.LoginDetails;
import com.cdac.repository.LoginDetailsRepository;

import lombok.RequiredArgsConstructor;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
	private final LoginDetailsRepository loginDetailsRepository;

	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		LoginDetails details=loginDetailsRepository.findByEmail(email)
				.orElseThrow(() -> new UsernameNotFoundException("User by email not found !!!!"));
		//=> user by email exists
		return new CustomUserDetails(details);
	}

}

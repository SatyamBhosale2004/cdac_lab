package com.cdac.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cdac.repository.LoginDetailsRepository;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {
	private final LoginDetailsRepository repo;
	private final PasswordEncoder encoder;

	@Override
	public void encodeUserPasswords() {
		repo.findAll().
		forEach(
				user -> user.setPassword(
						encoder.encode(user.getPassword())));

	}

}

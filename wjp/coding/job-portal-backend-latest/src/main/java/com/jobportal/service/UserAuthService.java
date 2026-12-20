package com.jobportal.service;

import com.jobportal.dtos.AuthRequest;
import com.jobportal.dtos.AuthResponse;

public interface UserAuthService {
//add a method for user authentication
	AuthResponse authenticate(AuthRequest request);
}

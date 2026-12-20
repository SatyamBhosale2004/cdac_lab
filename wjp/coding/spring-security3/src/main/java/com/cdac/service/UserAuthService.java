package com.cdac.service;

import com.cdac.dtos.AuthRequest;
import com.cdac.dtos.AuthResponse;

public interface UserAuthService {
//add a method for user authentication
	AuthResponse authenticate(AuthRequest request);
}

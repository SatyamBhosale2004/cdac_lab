package com.jobportal.dtos;

import com.jobportal.entities.Role;

//user id ,name, email , role , message
public record AuthResponse(Long id,String fullName,String email,Role role,String message) {

}

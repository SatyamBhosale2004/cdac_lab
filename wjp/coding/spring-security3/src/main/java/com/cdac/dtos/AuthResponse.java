package com.cdac.dtos;

import com.cdac.entities.Role;

//user id ,name, email , role , message
public record AuthResponse(Long id,String fullName,String email,Role role,String jwt) {

}

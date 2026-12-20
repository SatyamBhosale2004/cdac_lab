package com.cdac.dtos;
//get user id fullname phone reg amt for all users unders specific role
public record UserDto(Long userId,String fullName,String phone,int regAmount) {
//from record in core java it makes canonical const and private final fields 	
}

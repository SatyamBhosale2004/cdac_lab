package com.jobportal.custom.exceptions;

public class AuthenticationException extends RuntimeException {
public AuthenticationException(String errMesg) {
	super(errMesg);
}
}

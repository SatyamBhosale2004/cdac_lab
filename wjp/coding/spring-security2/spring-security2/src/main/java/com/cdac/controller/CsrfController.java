package com.cdac.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/protection")
public class CsrfController {

	// for demo of CSRF - public end point
	@GetMapping
	public ResponseEntity<?> getCsrfToken(CsrfToken token) {
		return ResponseEntity.ok(token);
	}

}

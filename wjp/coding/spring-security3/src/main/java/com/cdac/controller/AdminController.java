package com.cdac.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cdac.service.AdminService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {
	private final AdminService service;
	/*
	 * update password
	 */
	@PatchMapping("/password-encode")
	public ResponseEntity<?> encodeUserPasswords() {
		service.encodeUserPasswords();
		return ResponseEntity.ok("encoded passwords");
	}
	

}

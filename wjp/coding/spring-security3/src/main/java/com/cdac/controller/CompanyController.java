package com.cdac.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/companies")
public class CompanyController {
	//public end point
	@GetMapping
	public ResponseEntity<String> getAllCompanies() {
		return ResponseEntity.ok("Getting all Companies  Details");
	}
	//public end point
	@GetMapping("/{cid}")
	public ResponseEntity<String> getCompanyById(@PathVariable Long cid) {
		return ResponseEntity.ok("Getting specific  Company's  Details "+cid);
	}
	//authentication required + ROLE_ADMIN
	@PostMapping
	public ResponseEntity<String> addCompany() {
		return ResponseEntity.ok("Adding Company Details");
	}
	//authentication + ROLE_COMPANY required
	@PutMapping
	public ResponseEntity<String> updateCompany() {
		return ResponseEntity.ok("Updating Company Details");
	}
	//authentication + ROLE_ADMIN required
	@DeleteMapping
	@PreAuthorize("hasRole('ADMIN')")//SpEL - spring expression language
	public ResponseEntity<String> deleteCompany() {
		return ResponseEntity.ok("Deleting Company Details");
	}
	


}

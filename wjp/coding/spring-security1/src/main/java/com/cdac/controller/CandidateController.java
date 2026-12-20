package com.cdac.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/candidates")
public class CandidateController {
	//only for authentication , no specific role required
		@GetMapping
		public ResponseEntity<String>  getCandidateDetails() {
			return ResponseEntity.ok("getting candidate details upon authentication");
		}
}

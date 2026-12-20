package com.jobportal.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jobportal.dtos.CandidateRegistrationDTO;
import com.jobportal.dtos.CandidateRegistrationResponseDTO;
import com.jobportal.service.CandidateService;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/candidates")
@RequiredArgsConstructor
//@Validated
public class CandidateController {
	private final CandidateService candidateService;
	/*
	 * Desc - Get candidate details by its id
	 * URI - /candidates/{cid}
	 * Method - GET
		Request data - using path variable
		Successful Response - candidate resp dto SC 200
		Failed resp - SC 404

	 */
	@GetMapping("/{cid}")
	@Operation(description = "Get Candidate Details for the dashboard")
	public ResponseEntity<?> getCandidateDetails(@PathVariable @Positive
			Long cid)
	{
		System.out.println("in get candidate details "+cid);
		//try {
			//call service layer method
			return ResponseEntity.ok(
					candidateService.getCandidateDetailsById(cid));
//		} catch (Exception e) {
//			//=> invalid candidate id
//			return ResponseEntity.notFound().build();
//					//ResponseEntity.status(HttpStatus.NOT_FOUND).build();
//		}
	}
	@PostMapping("/register")
    public ResponseEntity<?>
            registerCandidate(
                @Valid @RequestBody CandidateRegistrationDTO request) {

        CandidateRegistrationResponseDTO response =
                candidateService.registerCandidate(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

}

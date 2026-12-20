package com.jobportal.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class CandidateRegistrationResponseDTO {

    private Long candidateId;
    private String fullName;
    private String email;
    private String phone;
    private String role;
    private String message;
}
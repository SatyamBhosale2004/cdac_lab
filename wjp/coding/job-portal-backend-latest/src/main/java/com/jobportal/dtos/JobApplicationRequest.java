package com.jobportal.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record JobApplicationRequest(
		@NotNull Long jobId,
		@NotNull Long candidateId,
		@NotBlank String coverLetter
		) {

}

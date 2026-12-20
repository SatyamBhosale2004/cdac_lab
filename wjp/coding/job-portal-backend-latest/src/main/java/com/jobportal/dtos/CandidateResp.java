package com.jobportal.dtos;

import java.time.LocalDate;

/*phone
- total experience in years 
- DoB
- linked in URL
*/

public record CandidateResp(String phone,Integer totalExperienceInYears,LocalDate dob,String linkedinUrl) {

}

package com.jobportal.dtos;

import com.jobportal.entities.JobType;

//job type , salary	, required experience in years , company name
public record JobCompanyDTO(JobType jobType,Integer salary,Integer requiredExperienceInYears,String companyName) {

}

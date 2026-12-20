package com.jobportal.dtos;

import com.jobportal.entities.ApplicationStatus;
import com.jobportal.entities.JobStatus;

//title , salary , location , status
public record JobDTO(String title1,Integer salary1,String location,ApplicationStatus applicationStatus,JobStatus jobStatus) {

}

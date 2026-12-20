package com.jobportal.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.jobportal.dtos.JobCompanyDTO;
import com.jobportal.entities.Job;
import com.jobportal.entities.JobStatus;
/*
 * Standard design Practice 
 * JobRepository should manage Job specific details
 */

public interface JobRepository extends JpaRepository<Job,Long> {
	/*
	 * Find all Available Jobs , including applied jobs (only as the 1st step)

Response - List of available Jobs DTO containing 
 - job type , salary	, required experience in years , company name
	 */
	@Query("select new com.jobportal.dtos.JobCompanyDTO(j.jobType,j.salary,j.requiredExperienceInYears,j.myCompany.companyName) from Job j where j.status=:sts")
	List<JobCompanyDTO> getAllAvailableJobsWithCompanyName(@Param("sts") JobStatus status);

	/*
	 * Find Available Jobs - with all the job's details, that a candidate has not applied to
	I/p - candidate id (using path variable) -- required ??
	Response - List of available Jobs DTO containing 
	 - job type , salary	, required experience in years , company name
	 */
	
	/*
	 * find job by its id & availability
	 */
	Optional<Job> findByIdAndStatus(Long jobId,JobStatus status);

}

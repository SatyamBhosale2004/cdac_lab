package com.jobportal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.jobportal.dtos.JobDTO;
import com.jobportal.entities.JobApplication;

public interface JobApplicationRepository extends JpaRepository<JobApplication,Long> {
	@Query("""
			
		select new com.jobportal.dtos.JobDTO(j.title,j.salary
		,j.location,ja.status,j.status)
			 from JobApplication ja join ja.appliedJob j 
			 where ja.applicant.id=:cid
			 
			""")
			List<JobDTO> findMyAppliedJobs(@Param("cid") Long candidateId);
	
	//check for dup application

		/*
		 * select ja from JobApplication ja where ja.applicant.id=:candidateId and 
		 * ja.appliedJob.id=:jobId
		 */
		boolean existsByApplicantIdAndAppliedJobId(Long candidateId,Long jobId);

}

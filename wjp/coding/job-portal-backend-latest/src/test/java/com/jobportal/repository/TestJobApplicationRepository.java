package com.jobportal.repository;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase.Replace;

import com.jobportal.dtos.JobDTO;

@DataJpaTest
@AutoConfigureTestDatabase(replace = Replace.NONE)
class TestJobApplicationRepository {
	//Field Level D.I
	@Autowired
	private JobApplicationRepository repo;
	

	@Test
	void testFindMyAppliedJobs() {
		List<JobDTO> myAppliedJobs = repo.findMyAppliedJobs(3l);
		myAppliedJobs.forEach(System.out::println);
		assertEquals(2, myAppliedJobs.size());
	}

}

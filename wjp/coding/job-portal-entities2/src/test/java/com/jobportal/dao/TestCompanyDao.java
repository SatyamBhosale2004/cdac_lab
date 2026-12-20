package com.jobportal.dao;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.jobportal.entities.Company;
import com.jobportal.utils.HibernateUtils;

class TestCompanyDao {
	private CompanyDao dao;

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		HibernateUtils.getSessionFactory();
	}

	@AfterAll
	static void tearDownAfterClass() throws Exception {
		HibernateUtils.getSessionFactory().close();
	}

	@BeforeEach
	void setUp() throws Exception {
		dao=new CompanyDaoImpl();
	}

	@AfterEach
	void tearDown() throws Exception {
	}

	@Test
	void testGetCompanyDetails() {
		Company company = dao.getCompanyDetailsById(1l);
		System.out.println(company);
		assertEquals(true, company.getCompanyName().equals("TechNova Solutions"));
		company.getJobs().forEach(System.out::println);
		assertEquals(true,company.getJobs().size());
		
	}

}

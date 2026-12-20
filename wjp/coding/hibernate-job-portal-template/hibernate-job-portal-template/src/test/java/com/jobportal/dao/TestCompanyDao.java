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
		dao = new CompanyDaoImpl();
	}

	@AfterEach
	void tearDown() throws Exception {
	}

	@Test
	void testGetCompany() {
		Company company = dao.getCompanyDetailsById(1l);
		System.out.println(company);
		assertEquals(true, company.getName().equals("TechNova Solutions"));
//		company.getJobs().forEach(System.out::println);//didnt do bidriecin real thats why need to keep data safe
		/*
		 * lazy initialization exception(jpa fetch type_
		 * hib thros this when u are trying to access un ftech data from db and its is repres by hibernate created uninit proxies and outside sessions scope 
		 * unfecth here is job details
		 * 
		 */
	}
	@Test
	void testGetCompanyWithJoinFetch() {
		Company company = dao.getCompanyDetailsByIdWithJoinFetch(1l);
		System.out.println(company);
		assertEquals(true, company.getName().equals("TechNova Solutions"));
		company.getJobs().forEach(System.out::println);
		assertEquals(2,company.getJobs().size());
//		System.out.println(company.getMyDetails()); will get lazyinit except as we getting unfetched data from outside the scope of session
	}

}

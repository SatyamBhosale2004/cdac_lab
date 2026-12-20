package com.jobportal.utils;

import static org.junit.jupiter.api.Assertions.*;

import org.hibernate.SessionFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class HibernateUtilsTest {
	private static SessionFactory sf;

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		sf=HibernateUtils.getSessionFactory();
	}

	@AfterAll
	static void tearDownAfterClass() throws Exception {
		sf.close();//clean up
	}

	@Test
	void testHibernateBootstrap() {
		assertNotNull(sf);
	}

}

package com.cdac.utils;

import static org.junit.jupiter.api.Assertions.*;

import org.hibernate.SessionFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;


class TestHibernateUtils {
	private static SessionFactory sf;
	@BeforeAll // to declare static method which gets called once before anyu tesdt case is called
	static void setUpBeforeClass() throws Exception {
		sf=HibernateUtils.getSessionFactory();
	}

	@AfterAll //after test caases are called
	static void tearDownAfterClass() throws Exception {
		 sf.close();//dbcp pool clean
	}

	@Test // to deckare test case
	void testHibernateBooting() {
		assertNotNull(sf);//static method of assertions class
	}

}

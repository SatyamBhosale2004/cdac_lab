package com.jobportal.utils;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class TestSF {

	@Test
	final void testHibernateBootstrap() {
		assertNotNull(HibernateUtils.getSessionFactory());
	}

}

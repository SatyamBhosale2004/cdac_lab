package com.jobportal.tester;

import org.hibernate.SessionFactory;

import com.jobportal.utils.HibernateUtils;

public class TestHibernate {
	public static void main(String args[]) {
		try(SessionFactory sf = HibernateUtils.getSessionFactory()){
			System.out.println("Hi");
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
}

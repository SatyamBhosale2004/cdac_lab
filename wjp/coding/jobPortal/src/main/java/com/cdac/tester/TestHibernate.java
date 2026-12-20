package com.cdac.tester;

import org.hibernate.SessionFactory;

import com.cdac.utils.HibernateUtils;

public class TestHibernate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try(SessionFactory sf = HibernateUtils.getSessionFactory()){
			System.out.println("Hibernate running");
			
		} catch (Exception e) {//jvm - sf.close() -> dbcp released
			e.printStackTrace();
		}
	}

}

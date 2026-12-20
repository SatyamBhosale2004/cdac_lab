package com.cdac.utils;
import org.hibernate.*;
import org.hibernate.cfg.Configuration;
public class HibernateUtils {
	private static SessionFactory sessionFactory;
	static {
		System.out.println("in static init block");
		sessionFactory = new Configuration()//creates empty config obj
				.configure()//loads props property
				.buildSessionFactory();//build session factory
	}
	//getter
	public static SessionFactory getSessionFactory() {
		return sessionFactory;
	}
}

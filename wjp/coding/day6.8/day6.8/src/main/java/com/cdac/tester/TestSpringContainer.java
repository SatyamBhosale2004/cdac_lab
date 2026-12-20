package com.cdac.tester;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.cdac.dependent.PublicSchool;
import com.cdac.dependent.School;

public class TestSpringContainer {

	public static void main(String[] args) {
		try (ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("bean-config.xml")) {
			System.out.println("SC up & running !!!!");
			//1. get bean - public school from SC
			School mySchool=ctx.getBean("public_school",PublicSchool.class);
			//B.L method
			mySchool.manageAcademics();
			mySchool.organizeSportsEvent();
			
			School mySchool2=ctx.getBean("public_school",PublicSchool.class);
			System.out.println(mySchool==mySchool2);//true : singleton , false:prototype
	
		} // JVM - ctx.close() -> SC shut down -> automatically call destroy - for singleton -> elligible for GC 
		catch (Exception e) {
			e.printStackTrace();
		}

	}

}

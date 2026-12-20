package com.cdac.tester;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.cdac.dependent.PublicSchool;
import com.cdac.dependent.School;

public class TestSpringContainer {
	public static void main(String args[]) {
		try (ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("bean-config.xml")) {
			System.out.println("Sc up and runnning");
			//1 get bean public school from sc
			School mySchool = ctx.getBean("public_school", PublicSchool.class);
			//BL method
			mySchool.manageAcademics();
			mySchool.organizeSportsEvent();
//			System.out.println("school funds "+mySchool.getFunds());
		}//jvm calss ctx.close() checks are there any singleton beans before closeing yes so calls destroy ()  
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}

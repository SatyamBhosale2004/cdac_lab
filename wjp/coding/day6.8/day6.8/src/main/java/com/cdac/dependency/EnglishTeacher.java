package com.cdac.dependency;

import org.springframework.stereotype.Component;

//spring bean - singleton and eager  and bean id is eng
@Component("eng") //just this will devide id by himselft so need to def id like englishTeacher but need eng equivalent bean tag <bean id = "eng" class ="com.amdall/>

public class EnglishTeacher implements Teacher {
	public EnglishTeacher() {
		System.out.println("In constructor - " + getClass());
	}

	@Override
	public void teach() {
		System.out.println("Practice English Grammar");
	}

}

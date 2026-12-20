package com.cdac.dependent;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cdac.dependency.Coach;
import com.cdac.dependency.Teacher;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

/*
 * autowire constructor - constructor based D.I (  dependency -> dependent)
 * PublicSchool
 * 
 * - Teacher (mandatory)
 * - Coach : (mandatory)
 * 
 * objective pubicschool mult teachers mult coeaches
 * singleton and eager 
 * id same as tester public_school
 * use field level dependency injec
 */
@Component("public_school")

public class PublicSchool implements School {
	
	//sc cehcks are there any spring berans? that are of the type teacher
	//finds 3 matches creates 3 teacher [] and injects array in field and passes to public schooll
	@Autowired //sc tries to match by the name or by dt
	private Teacher[] subjectTeachers;
	//same as teacher just finds 3 and creates coach[]
	//note = in field level di  depedent first then dependency which is bad as here in public school we will get null and not recommended and const based di better 
	@Autowired
	private Coach[] sportsCoaches;
	public PublicSchool() {
		System.out.println("in constructor "+getClass()+" teachers "+subjectTeachers+" coaches" +sportsCoaches);
	}

	// B.L
	@Override
	public void manageAcademics() {
		System.out.println("Managing academics here -");
		for (Teacher t : subjectTeachers)
		{
			t.teach();
		}
	}
	
	// B.L

	@Override
	public void organizeSportsEvent() {
		System.out.println("Preparing for sports event");
		for (Coach c : sportsCoaches) {
			System.out.println(c.getDailyWorkout());
		}

	}

	// init called by sc for both singelton and protottype
	@PostConstruct
	public void myInit() // throws Exception
	{
		System.out.println("in init teachers "+subjectTeachers+" coaches" +sportsCoaches);

	}

	// destroy oly for signleton 
	@PreDestroy
	public void myDestroy() // throws Exception
	{
		System.out.println("in destroy");
	}

	

	

}

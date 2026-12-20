package com.cdac.dependent;

import com.cdac.dependency.Coach;
import com.cdac.dependency.MathsTeacher;
import com.cdac.dependency.Teacher;

/*
 * Publicschool funds(mandatory
 * teacher(mandat
 * coach(optional for fatcory based mandatory as no const no setter so dependency first 
 * 
 * autowiring byName - setter based di
 * first dependent
 * PublicSchool
 * so teaher optional
 * coach optional 
 * 
 * constructire based di
 * depcy->nt
 * teacher and coach mandat
 */
public class PublicSchool implements School {
//	private long funds;
	private Teacher[] subjectTeachers;// = new MathsTeacher();
	private Coach[] sportsCoaches;
	// constructoe based di
	// made private fro factory based di
//	private PublicSchool(long funds,Teacher myTeacher,Coach myCoach) {
	// autowiringByname
//	public PublicSchool() {
	//autoweiring const(byType)
	public PublicSchool(Teacher[] subjectTeacher,Coach[] sportsCoach) {
		System.out.println("In constructor - " + getClass());
//		this.funds=funds;
		this.subjectTeachers = subjectTeacher;
		this.sportsCoaches = sportsCoach;
	}

	// bl
	@Override
	public void manageAcademics() {
		System.out.println("Managing academics here -");
//		subjectTeacher.teach();\
		for(Teacher t : subjectTeachers)
			t.teach();
	}

	// bl
	@Override
	public void organizeSportsEvent() {
		// TODO Auto-generated method stub
		System.out.println("preparing for sports event");
//		System.out.println(sportsCoach.getDailyWorkout());
		for(Coach c:sportsCoaches)
			System.out.println(c.getDailyWorkout());
	}

	// init
	public void myInit() {
		System.out.println("in init");
	}

	// destroy
	public void myDestroy() {
		System.out.println("in destroy");
	}

	// setter based di

//	public void setSportsCoach(Coach sportsCoach) {
//		System.out.println("in setter-coach");
//		this.sportsCoach = sportsCoach;
//	}
	// for FACT BASED DI COMMENT SETTER
	// to view funds
//	public long getFunds() {
//		return funds;
//	} commented cuz autowiring
	// factory based di
//	public static PublicSchool myFactoryMethod(long funds,Teacher teacher,Coach coach) {
//		System.out.println("in fact");
//		return new PublicSchool(funds,teacher,coach);
//	}	

//	public void setSubjectTeacher(Teacher subjectTeacher) {
//		System.out.println("in set - teacher");
//		this.subjectTeacher = subjectTeacher;
//	}
//
//	public void setSportsCoach(Coach sportsCoach) {
//		System.out.println("in set - coach");
//		this.sportsCoach = sportsCoach;
//	}

}

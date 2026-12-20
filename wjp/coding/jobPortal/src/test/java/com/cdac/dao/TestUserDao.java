package com.cdac.dao;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.List;

import org.hibernate.SessionFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.cdac.dtos.UserDto;
import com.cdac.entities.User;
import com.cdac.entities.UserRole;
import com.cdac.utils.HibernateUtils;

class TestUserDao {
	private static SessionFactory sf;
	private UserDao dao; 
	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		sf=HibernateUtils.getSessionFactory();
	}

	@AfterAll
	static void tearDownAfterClass() throws Exception {
	sf.close();
	}

	@BeforeEach
	void setUp() throws Exception {
		dao = new UserDaoImpl();
	}
	@Test
	void testUserSignUp() {
		//create new user obj
		User user = new User("Satyam Bhosale","satyam@gmail.com","satyam#123",LocalDate.parse("2004-02-08"),"123456789",UserRole.ROLE_CANDIDATE,500);
		String msg = dao.userSignUp(user);
		assertEquals(true,msg.contains("successfully"));//excpected res,actual res after testcase
	}
	
	@Test
	void testUserGetDetailsById() {
		User user = dao.getUserDetailsById(1l);
		//1 expected res 2 actual res
		//500 for satyam old entry
		if(user!=null)
			assertEquals(500,user.getRegAmount());//excpected res,actual res after testcase
		
	}
	
	@Test 
	void testAllUsers() {
		List<User> users = dao.getAllUsers();
		users.forEach(System.out::println);
		assertEquals(7,users.size());
	}
	@Test 
	void testUserSignIn() {
		User user = dao.userSignIn("satyam@gmail.com", "satyam#123");
		assertEquals(1L,user.getUserId());
	}
	@Test
	void testDeleteUserByEmail() {
		String msg = dao.deleteUserByEmail("sneha.patil@gmail.com");
		assertEquals(true,msg.contains("deleted"));
	}
	@Test
	void testGetSelectedUserDeatils() {
		List<UserDto> list = dao.getSelectedUserDetails(UserRole.ROLE_CANDIDATE);
		list.forEach(System.out::println);
		assertEquals(4,list.size());
	}
	@Test
	void testApplyDiscountInRegAmount() {
		String msg = dao.applyDiscountInRegAmount(UserRole.ROLE_COMPANY, 100);
		assertEquals(true,msg.contains("2"));
	}
}

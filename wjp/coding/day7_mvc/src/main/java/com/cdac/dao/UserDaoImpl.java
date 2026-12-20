package com.cdac.dao;

import java.util.List;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.cdac.entities.LoginDetails;

@Repository // declares a spring bean containing DAL (@Component)
public class UserDaoImpl implements UserDao {
	// dependency
	@Autowired //SC tries to match by data type
	private SessionFactory factory;

	@Override
	public List<LoginDetails> getAllUsers() {
		
		return factory.getCurrentSession() //Session
				.createQuery("select l from LoginDetails l where l.status=true",LoginDetails.class)//Query
				.getResultList();
				
	}

}

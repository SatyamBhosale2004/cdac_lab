package com.cdac.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cdac.dao.UserDao;
import com.cdac.entities.LoginDetails;

@Service //declares a spring bean - B.L (@Component)
@Transactional(readOnly = true)
public class UserServiceImpl implements UserService {
	//dependency
	@Autowired //SC matches by data type
	private UserDao userDao;

	@Override
	public List<LoginDetails> getAllUsers() {
		// TODO Auto-generated method stub
		return userDao.getAllUsers();
	}

}

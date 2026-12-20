package com.cdac.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.cdac.service.UserService;

@Controller //declares spring bean - request hanling logic - Handler
@RequestMapping("/users") //base url pattern
public class UserController {
	//dependency - Service Layer interface
	@Autowired //by data type
	private UserService userService;
	
	public UserController() {
		System.out.println("in ctor "+getClass());
	}
	/*
	 * Desc - get all available users
	 * URI - /users/list
	 * Method - GET
	 * Render - LVN + Model map (List<User>)
	 */
	@GetMapping("/list")
	public String renderUserList(Model map) {
		System.out.println("in render list "+map);
		//invoke service layer method -> add the results under model map
		map.addAttribute("user_list",userService.getAllUsers());
		return "user/list";//AVN - /WEB-INF/views/user/list.jsp
		
	}

}

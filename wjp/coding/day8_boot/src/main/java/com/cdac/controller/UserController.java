package com.cdac.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.cdac.service.UserService;

import lombok.RequiredArgsConstructor;

@Controller //declares spring bean - request hanling logic - Handler
@RequestMapping("/users") //base url pattern
@RequiredArgsConstructor //lombok gen a param const inludeing final as well as non null fields
/*
 * Spring 5.x onwards
 * it auto adds @Autowired(Spring cont matches by data type) on the parameterized constructor 
 */

public class UserController {
	//dependency - Service Layer interface
//	@Autowired //by data type
	private final UserService userService;
	
//	public UserController(UserService userService) {
//		System.out.println("in ctor "+getClass());
//		this.userService=userService;
//	}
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
		map.addAttribute("users",userService.getAllUsers());
		return "user/list";//AVN - src/main/resources/templates/user/list.html
	}
	/*
	 * desc - soft delete user details by id
	 * uri /users/de;eye/{userId}
	 * methid - get
	 * db action soft delete
	 * upon deleteion redirect the client to the ipdated list view
	 */
	@GetMapping("/delete/{userId}")
	public String softDeleteUserDetails(@PathVariable Long userId,Model map) {
		System.out.println("in del user details "+userId+ " "+map);
		//invoke service layer method to soft delete (update) user details 
		map.addAttribute("msg",userService.deleteUserDetailsById(userId));
		//navigate (forward) the client to the list view 
		return "redirect:/users/list";
		
	}
	
}

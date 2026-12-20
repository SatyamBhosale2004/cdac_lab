package com.cdac.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cdac.entities.LoginDetails;
import com.cdac.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController//=@Controller - at the class level + @ResponseBody added implicitly on the ret types of all req  handling methods
@RequestMapping("/users")
@CrossOrigin(origins = "http://localhost:3000")
@RequiredArgsConstructor
public class UserController {
	//depcy
	private final UserService userService;
	/*
	 * Desc - Get all available users
	 * URI - /users
	 * Method - GET
	 * Resp - List<User> -> JSON[] : jackson : @ResponseBody
	 */
	@GetMapping
	public List<LoginDetails> getAllAvailableUsers() {
		System.out.println("get all users ");
		return userService.getAllAvailableUsers();
	}
	/*
	 * Desc - Register new user
	 * URI - /users
	 * Method - POST
	 * Resp - String message
	 */
	@PostMapping
	public String registerNewUser(@RequestBody LoginDetails details)
	{
		System.out.println("in register "+details);
		return userService.addNewUser(details);
	}
	/*
	 * Desc - Get  user details by id
	 * URI - /users/{userId}
	 * Method - Get
	 * Resp - LoginDetails
	 */
	@GetMapping("/{userId}")
	public LoginDetails getUserDetailsById(@PathVariable Long userId) {
		System.out.println("in get user by id "+userId);
		try {
		return userService.getUserDetailsById(userId);
		} catch (Exception e) {
			System.out.println("err "+e);
			return null;
		}
	}
	
	/*
	 * Desc - Update complete  user details 
	 * URI - /users/{userId}
	 * Payload - request body - updated user details
	 * Method - PUT
	 * Resp - String message
	 */
	@PutMapping("/{userId}")
	public String updateUserDetails(@RequestBody LoginDetails details,@PathVariable Long userId)
	{
		System.out.println("update user "+userId+" details");
		return userService.updateUserDetails(userId,details);
	}
	/*
	 * Desc - Delete  user details by id
	 * URI - /users/{userId}
	 * 
	 * Method - Delete
	 * Resp - String message
	 */
	@DeleteMapping("/{uid}")
	public String deleteUserdetailsById(@PathVariable Long uid)
	{
		System.out.println("delete user "+uid);
		return userService.deleteUserDetails(uid);
	}
	
	
	
	
	
	
	
	

}

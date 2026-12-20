package com.cdac.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.cdac.entities.LoginDetails;
import com.cdac.service.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Controller //declares spring bean - request handling logic - Handler
@RequestMapping("/users") //base url pattern
@RequiredArgsConstructor //Lombok generates a parameterized ctor including final as well as  non-null fields.
/*
 * Spring 5.x onwards 
 * - it auto adds @Autowired (SC matches by data type) 
 * on the parameterized ctor 
 */
public class UserController {
	//dependency - Service Layer interface
	private final UserService userService;
	
	
	/*
	 * Desc - get all available users
	 * URI - /users/list
	 * Method - GET
	 * Render - LVN + Model map (List<User>)
	 * HandlerMapping bean
	 * Key - GET /users/list
	 * Value - UserController.renderUserList
	 */
	@GetMapping("/list")
	public String renderUserList(Model map) {
		System.out.println("in render list "+map);
		//invoke service layer method -> add the results under model map
		map.addAttribute("users",userService.getAllUsers());
		return "user/list";//AVN - src/main/resources/templates/user/list.html
		
	}
	/*
	 * Desc - soft delete user details by id
	 * URI -> /users/delete/{userId}
	 * Method - GET
	 * DB Action - soft delete
	 * Upon deletion -> redirect the client to the updated list view.
	 */
	@GetMapping("/delete/{userId}")
	public String softDeleteUserDetails(@PathVariable Long userId,Model map)
	{
		System.out.println("in del user details "+userId+" "+map);
		//invoke service layer method to soft delete (update) user details
		map.addAttribute("msg",userService.deleteUserDetailsById(userId));
		//navigate (forward) the client to the list view
		return "redirect:/users/list";
		
	}
	/*
	 * Internal - return "redirect:/users/list";
	 * Equivalent Java Code - response.sendRedirect("users/list");
	 * -WC sends immediate temporary redirect resp
	 * SC 302 (redirect) , Location - users/list , Body - Empty
	 * Web client -> browser sends auto new redirect request
	 * GET http://host:port/ctx_path/users/list , cookie - JSESSIONID ..
	 * -> D.S -> H.M -> renderUserList -> D.S -> calls the method
	 */
	/*
	 * After Clicking on the link - Candidate Signup
		URL - http://localhost:8080/users/add , Method - GET
		Action - Render the form , bound with model
	 */
	@GetMapping("/add")
	public String renderCandidateSignUpForm(Model map)
	{
		System.out.println("in render sign up form "+map);//{}
		//for data binding model -> view , add model attribute
		map.addAttribute("user", new LoginDetails());
		return "user/add"; //AVN - templates/user/add.html
	}
	/*
	 * After Submitting the candidate signup form
		URL - http://localhost:8080/users/add , Method - POST
		Data binding from request body -> method argument (@ModelAttribute)
		To invoke the validation rules on request body - @Valid
		Action - In case of validation failure -> forward to signup form , highlighted with errors
		In case of success -> save candidate details in the DB -> redirect the client to user list
	 */
	@PostMapping("/add")
	public String processCandidateSignUpForm(@ModelAttribute("user") @Valid LoginDetails details,BindingResult bindingResult) {
		//chekc for validaiton errors
		if(bindingResult.hasErrors())
		{
			//forward the client back to the sign up form
			return "user/add";
		}
		//= sucess no errors / PL(pres logic/layer) validan err so justneed to save now soinvoke service layer meth
		
		System.out.println("reg status "+userService.signUpCandidate(details));
		return null;
	}
	
	
	
	

}

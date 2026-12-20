package com.cdac.controller;

import java.time.LocalTime;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller //declares spring bean - request handling logic - Handler

/*
 * Spring 5.x onwards 
 * - it auto adds @Autowired (SC matches by data type) 
 * on the parameterized ctor 
 */
public class HomeController {
	
	
	
/*
	 * Render home page
	 */
	@GetMapping("/")
	public String renderHomePage(Model map) {
		System.out.println("in render home page ");
		map.addAttribute("server_time", LocalTime.now());
		return "home";//AVN - src/main/resources/templates/home.html
		
	}

}

package com.cdac.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
	public HomeController() {
		System.out.println("in ctr "+getClass());
	}
	
	/*
	 * get -> url / 
	 * renderHomePage method
	 * send back lvn to fc
	 */
	@GetMapping("/")
	public String renderHomePage(){
		System.out.println("in controller method");
		return "home";
	}
}

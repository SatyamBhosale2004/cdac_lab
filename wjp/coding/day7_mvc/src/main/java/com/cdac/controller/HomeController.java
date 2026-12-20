package com.cdac.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller //declares a spring bean that contains req handling logic
public class HomeController {
	public HomeController() {
		System.out.println("in ctor of "+getClass());
	}
	/*
	 * Request Handling method
	 * - to render index page(index.jsp)
	 * HTTP Method - GET
	 * URI - /
	 * Entry in Handler Mapping bean
	 * Key - GET /
	 * Value - com.cdac.controller.HomeController.renderHomePage
	 */
	@GetMapping("/")
	public String renderHomePage() {
		System.out.println("in render home page");
		return "index";//LVN - logical view name , AVN - /WEB-INF/views/index.jsp
		/*
		 * Handler returns LVN -> D.S
		 */
	}
	

}

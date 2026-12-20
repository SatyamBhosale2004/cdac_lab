package com.cdac.controller;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller // mandatory
@RequestMapping("/test") // optional annotation to specify class level base url pattern
public class TestController {
	public TestController() {
		System.out.println("in ctor of "+getClass());
	}
	/*
	 * Entry in H.M
	 * key - GET /test/test1
	 * value - TestController.renderModelAndView
	 * add request handling method 
	 * - to return LVN + Model Attribute/s (result)
	 *  - ModelAndView -class
	 *  public ModelAndView(String viewName,String modelAttrName,Object modelAttrValue)
	 * 
	 */
	@GetMapping("/test1")
	public ModelAndView renderModelAndView() {
		System.out.println("in render model n view");
		return new ModelAndView("display/display1", "server_ts", LocalDateTime.now());
	}
	/*
	 * AVN - /WEB-INF/views/display/display1.jsp
	 */
	
	/*
	 * URI /test/test2
	 * Method - GET
	 * Testing Model Map
	 */
	@GetMapping("/test2")
	public String testModelMap(Model modelMap)
	{
		System.out.println("in model map "+modelMap);//{}
		modelMap.addAttribute("server_time", LocalTime.now())
		.addAttribute("number_list", List.of(10, 20, 30));
		System.out.println("later model map "+modelMap);//{....}
		return "display/display2";
	}
	/*
	 * Handler's method rets explicitly -> LVN -> D.S
	 * SC sends  model map implicitly -> D.S
	 * D.S -> sends LVN -> V.R -> AVN (/WEB-INF/views/display/display2.jsp -> D.S
	 * D.S -> checks for model attributes -> yes -> adds under request scope
	 * -> forward the client to JSP in the same request
	 */
	
	
}

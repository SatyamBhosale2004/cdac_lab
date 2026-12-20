package com.cdac.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
	@GetMapping
	public List<Integer> testMe(){//@Responsebiody is implicit cuz of rest conroller 
		return List.of(10,20,30,40);
	}
}

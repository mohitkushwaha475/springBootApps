package com.mohit.springsecuirityBasicAuth.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public  class DemoController {

	
//	@GetMapping("/greet")
//	public String greet() {
//		return "greet";
//	}
	
	@GetMapping("/index")
	public String home() {
		return "home";
	}
}

package com.neosoft.Restcontroller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.GetExchange;

@RestController
public class Controller {
	@GetMapping("/admin/home")
	public String adminHome() {
		
		return "Welcome to admin Homepage ";
		
		
	}
	
	@GetMapping("/user/home")
	public String userHome() {
		
		return "Welcome to user Homepage ";
		
		
	}
	
	@GetMapping("/")
	public String homepage() {
		return "welcome to hompepage ";
	}
	
	
	
	
	
	
	
	
	

}

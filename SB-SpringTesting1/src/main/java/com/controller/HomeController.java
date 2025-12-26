package com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.userService.UserService;

@RestController
public class HomeController {
	

	private UserService us;
	
	@Autowired
	public HomeController(UserService us) {
		this.us = us;
		
	}
	
	@GetMapping("/Welcome")
	public String getMad() {
		
		return us.getCallFromService();
	}

}

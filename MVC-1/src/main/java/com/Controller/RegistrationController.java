package com.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import com.Entity.User;
import com.UserService.UserService;

@Controller
public class RegistrationController {
	
	@Autowired
	public UserService us;

	@RequestMapping("/reg")
	public String registerUser(@ModelAttribute User user) {
		us.registrUserInService(user);
		return "index";

	}

}

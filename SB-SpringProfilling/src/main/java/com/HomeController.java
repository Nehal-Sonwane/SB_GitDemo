package com;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
	
	@Value(value = "${name}")
	private String firstName;
	
	@GetMapping("/")
	public String getMsg() {
		return firstName;
	}

}

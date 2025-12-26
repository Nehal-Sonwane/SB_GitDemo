package com.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Entity.User;

@RestController
public class HomeController {
	
	@Autowired
	private JavaMailSender jms;
	
	@PostMapping(value = "/reg")
	public ResponseEntity<?> registerUser(@RequestBody User user) {
		
		SimpleMailMessage smm = new SimpleMailMessage();
		
		smm.setTo("nehalsonvane.skn.comp@gmail.com", "nehalsonvane416@gmail.com");
		smm.setSubject("User Registration completed!!!");
		smm.setText("Welcome to our website");
		jms.send(smm);
		
		return new ResponseEntity("Done", HttpStatus.OK);
		
	}
	
	

}

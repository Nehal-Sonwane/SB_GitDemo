package com.Testing;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.Controller.Calculator;


@SpringBootTest
public class UserTesting {
	
	private static com.Controller.UserValidation userval;
	
	@BeforeAll
	public static void UserValidation() {

		userval= new com.Controller.UserValidation();
		

	}
	
	@Test
	public void uservalidationNameTest() {
		
		String result = userval.uservalidationforName();
		
		assertEquals("nehal", result);
	}
	
	@Test
	public void uservalidationContactTest() {
		
		long mobno = userval.userValidationforContact();
		
		assertEquals(7756895945l, mobno);
	}

}

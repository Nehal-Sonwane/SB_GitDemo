package com.Controller;

import java.util.Scanner;
import java.util.regex.Pattern;

import com.Entity.User;

public class UserValidation{
	
	static User user = new User();
	

	public String uservalidationforName() {
		user.setName("nehal");
		
		String uname = user.getName();
    	
				if(Pattern.matches("[A-Za-z]+", uname)){
    		System.out.println("Valid user name");
    	}
    	else {
    		System.out.println("Invalid user name");
    		
    	}
    	return "nehal";
    	
	}
	public static long userValidationforContact() {
		user.setContact(7756895945l);
		
		long cont = user.getContact();
		
		String mobNoStr = String.valueOf(cont);
    	
		if(mobNoStr.length() == 10 && (mobNoStr.startsWith("9") || mobNoStr.startsWith("8") || mobNoStr.startsWith("7") || mobNoStr.startsWith("6"))){
    		System.out.println("Valid Contact");
    	}else {
    		System.out.println("Invalid contact");
    		
    	}
		return 7756895945l;
	}

}

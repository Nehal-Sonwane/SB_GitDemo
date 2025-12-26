package com.DTO;

import com.Model.User;

import lombok.Data;

@Data
public class UserDTO {
	
	private String uname;
	
	private int ucontact;
	
	private String ugender;
	
	private String uadd;
	
	private String msg;
	
	public void save(User user) {
		
	}

}

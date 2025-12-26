package com.Service;

import com.DTO.UserDTO;
import com.Model.User;

public interface UserService{

	void registerUserInService(User user);
	
	UserDTO getSingleUserByID(int id);

	User updateUserdetails(int id, User updateduser);

	int deleteUser(int id);

	

}

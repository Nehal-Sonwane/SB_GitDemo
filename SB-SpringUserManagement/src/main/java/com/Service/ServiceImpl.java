package com.Service;

import javax.transaction.Transactional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Controller.HomeController;
import com.DTO.UserDTO;
import com.Model.User;
import com.Repo.UserRepo;

@Service
public class ServiceImpl implements UserService{
	
	private static final Logger logger = LoggerFactory.getLogger(ServiceImpl.class);
	
	@Autowired
	private UserRepo ur;

	@Override
	@Transactional
	public void registerUserInService(User user) {
		if(user != null) {
			ur.save(user);
			logger.info("User register sucessfully", user);
		}else {
			logger.info("null user");
		}
		
		
	}

	@Override
	public UserDTO getSingleUserByID(int id) {
		 UserDTO ud = new UserDTO();
	        try {
	            User user = ur.findById(id).orElse(null);
	            if (user != null) {
	                ud.setUname(user.getUname());
	                ud.setUcontact(user.getUcontact());
	                ud.setUadd(user.getUadd());
	                ud.setUgender(user.getUgender());
	                logger.info("User found: {}", user);
	            } else {
	                ud.setMsg("User ID is invalid");
	                logger.warn("Invalid user ID", id);
	            }
	        } catch (Exception e) {
	            logger.error("Error fetching user with ID", id, e.getMessage());
	        }
	        return ud;
	}

	@Override
	public User updateUserdetails(int id, User updateduser) {
		 User user = ur.findById(id).orElse(null);
         user.setUname(updateduser.getUname());
         user.setUcontact(updateduser.getUcontact());
         user.setUadd(updateduser.getUadd());
         user.setUgender(updateduser.getUgender());
         ur.save(user);
         logger.info("User updated successfully", user);
         return user;
	}

	@Override
	public int deleteUser(int id) {
		 if (ur.existsById(id)) {
	            ur.deleteById(id);
	            logger.info("User deleted successfully", id);
	            return id;
	        } else {
	            logger.warn("User not found for deletion", id);
	            return id;
	        }
	    }

	}



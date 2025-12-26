package com.Controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.DTO.UserDTO;
import com.Model.User;
import com.Service.UserService;

@RestController
public class HomeController {
	
	private static final Logger logger = LoggerFactory.getLogger(HomeController.class);
	
	@Autowired
	private UserService us;
	
	@PostMapping(value = "/reg")
	public ResponseEntity<?> registerUser (@RequestBody User user){
		logger.info("received request for given user...");
		us.registerUserInService(user);
		logger.info("User register Sucessfully !!!");
		return new ResponseEntity("User register Sucessfully !!!", HttpStatus.OK);
	}
	

    @GetMapping("/getUsingID/{id}")
    public ResponseEntity<?> getUsingId(@PathVariable("id") int id) {
        logger.info("Received request to fetch user with ID: {}", id);
        UserDTO ud = us.getSingleUserByID(id);
        if (ud.getUname() != null) {
            logger.info("User successfully found: {}", ud);
        } else {
            logger.warn("User not found for ID: {}", id);
        }
        return new ResponseEntity(ud, HttpStatus.OK);
    }
    
    @PutMapping("/updateUser/{id}")
    public User updateUserdetails(@PathVariable("id") int id, @RequestBody User updateduser) {
       
            
            logger.info("User updated successfully");
            return us.updateUserdetails(id, updateduser);
    }
    
    @DeleteMapping("/deleteUser/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable("id") int id) {
        logger.info("Received request to delete user with ID: {}", id);
        try {
            int isDeleted = us.deleteUser(id);
            logger.info("User updated successfully", isDeleted);
            return new ResponseEntity(isDeleted, HttpStatus.OK);
        } catch (Exception e) {
            logger.error("Error deleting user with ID ", id, e.getMessage());
            return new ResponseEntity("Error deleting user", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
	

}

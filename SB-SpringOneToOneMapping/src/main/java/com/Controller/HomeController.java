package com.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Entity.Adhar;
import com.Entity.Person;
import com.Service.PersonService;

@RestController
@RequestMapping("/exponent/api")
public class HomeController {
	
	@Autowired
	private PersonService ps;
	
	@PostMapping("/addPersonWithAdhar")
	public ResponseEntity<?> addPersonWithAdhar(@RequestBody Person person){
		
		boolean result = ps.savePerson(person);
		
		if(result) {
			 return new ResponseEntity("Person saved", HttpStatus.CREATED);
		}else {
			 return new ResponseEntity("Person Not Found", HttpStatus.INTERNAL_SERVER_ERROR);
		}
	
	}
	
	@GetMapping("/displayPersonDetailsOnlyById")
	public ResponseEntity<?> displayPersonDetailsOnlyById(@RequestParam("pid") int id){
		
		Person per = ps.getAlldetails(id);
		
		if (per.getPname() != null) {
            System.out.println("Valid Person");
        } else {
            System.out.println("Invalid Person");
        }
        return new ResponseEntity(per, HttpStatus.OK);
        
	}
	
	@PutMapping("/updateAdharDetailsUsingPID/{pid}")
    public ResponseEntity<?> updateAdharDetailsUsingPerson(@PathVariable("pid") int pid , @RequestBody Adhar updatedadhar ) {
       
		Adhar adhar = ps.updateAdharDetailsOnly(pid, updatedadhar);
		
           if(adhar != null) {
        	   return new ResponseEntity(adhar, HttpStatus.OK);
           }else {
        	   return new  ResponseEntity("Invalid id", HttpStatus.INTERNAL_SERVER_ERROR); 
           }
    }
	
	@DeleteMapping("deletePersonDetailsUsingPid/{pid}")
	public ResponseEntity<?> deletePersonDetailsUsingPid(@PathVariable("pid") int pid){
		
		Adhar adhar = ps.deletePersondetailsOnly(pid);
		

        if(adhar != null) {
     	   return new ResponseEntity("Person deleted", HttpStatus.OK);
        }else {
     	   return new  ResponseEntity("Invalid id", HttpStatus.INTERNAL_SERVER_ERROR); 
        }
	}
	

	@DeleteMapping("deleteAdharDetailsUsingPid/{pid}")
	public ResponseEntity<?> deleteAdharDetailsUsingPid(@PathVariable("pid") int pid){
		
		Adhar adhar = ps.deleteAdhardetailsOnly(pid);
		

        if(adhar != null) {
     	   return new ResponseEntity("Adhar deleted", HttpStatus.OK);
        }else {
     	   return new  ResponseEntity("Invalid id", HttpStatus.BAD_REQUEST); 
        }
	}

}

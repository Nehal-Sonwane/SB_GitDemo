package com.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Entity.Employee;
import com.Repository.EmployeeRepo;

@RestController
public class HomeController {
	
	@Autowired
	private EmployeeRepo er;
	
	//add employee
	@PostMapping("/addemp")
	public String addEmployee(@RequestBody Employee emp) {
		System.out.println("I am in controller");
		if(emp != null) {
			er.save(emp);
		}else {
			System.out.println("Invalid employee");
		}
		return "employee added";
	}
	
	// get count
	@GetMapping("/getcount")
	public String getCount() {
		long count = er.count();
		return String.valueOf(count);
	}
	
    //find all employee
	@GetMapping("/getallemp")
	public List<Employee> getAllDetails() {

		List<Employee> allEmp = (List<Employee>) er.findAll();

		return allEmp;
	}
	
	//find by id
		@GetMapping("/getempid")
		public Optional<Employee> getDetailsById(@RequestParam("eid") int id) {
			
			Optional<Employee> empById = er.findById(id);
			
			return empById;
		}
		
	//get all by id
		//public List<Employee> getAllDetailsById(@RequestParam("eid") int id){
		//	List<Employee> allEmpById =er.findAllById(id);
		//}
	
		
		//update employee
		@PutMapping("/updateEmp")
		public String updateEmployee(@RequestBody Employee emp) {
			
			System.out.println("I am in controller");
			if(emp != null) {
				er.save(emp);
			}else {
				System.out.println("Invalid employee");
			}
			return "employee updated";
			
		}
		
		
		
	// exits by id
	@GetMapping("/existById")
	public boolean existById(@RequestParam("eid") int id) {
		boolean existid = er.existsById(id);
		return existid;
	}
	
	

	//delete by single id
	@DeleteMapping("/delSingId")
	public String deleteBySingleId(@RequestParam("eid") int id) {
		 er.deleteById(id);
		 return "employee deleted";
	}
	
	
}

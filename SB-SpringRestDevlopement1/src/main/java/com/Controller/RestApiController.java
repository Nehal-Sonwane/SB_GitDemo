package com.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.Entity.Employee;


@RestController
public class RestApiController {
	
	@Autowired
	private RestTemplate rt;
	
	@PostMapping("/addEmp")
	public ResponseEntity<?> AddEmpInAPI(@RequestBody Employee emp) {
		String api = "http://localhost:5050/addemp";

		HttpEntity<Object> entity = new HttpEntity<Object>(emp);

		ResponseEntity<String> exchange = rt.exchange(api, HttpMethod.POST, entity, String.class);

		return new ResponseEntity(exchange.getBody(), HttpStatus.OK);
	}
	
	@GetMapping("/getdetailsofemployee")
	public ResponseEntity<?> getDetailsFromAPI() {
		
		String api = "http://localhost:5050/getallemp";
		
		HttpHeaders hh = new HttpHeaders();

		HttpEntity<String> entity = new HttpEntity<String>(hh);

		ResponseEntity<String> exchange = rt.exchange(api, HttpMethod.GET, entity, String.class);

		return exchange;

	}
	
	@DeleteMapping("/deleteEmpByID")
	public ResponseEntity<?> DeleteAPI(@RequestParam("eid") int id) {
		System.out.println(id);
		
		String api = "http://localhost:5050/delSingId" + id;

		//rt.delete(api);
		
		HttpHeaders hh = new HttpHeaders();
		
		HttpEntity<String> entity = new HttpEntity<String>(hh);

		ResponseEntity<String> exchange = rt.exchange(api, HttpMethod.DELETE, entity, String.class);

		return new ResponseEntity("deleted", HttpStatus.OK);
	}
	
	@PutMapping("/upadteEmp")
	public ResponseEntity<?> UpdateAPI(@RequestBody Employee emp) {
		System.out.println("I am in restApi controller");
		String api = "http://localhost:5050/updateEmp";
		HttpEntity<Object> entity = new HttpEntity<Object>(emp);

		ResponseEntity<String> exchange = rt.exchange(api, HttpMethod.PUT, entity, String.class);

		return new ResponseEntity(exchange.getBody(), HttpStatus.OK);
	}



}

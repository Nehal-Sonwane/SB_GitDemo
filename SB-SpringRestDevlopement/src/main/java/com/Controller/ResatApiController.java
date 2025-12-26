package com.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.Entity.User;

@RestController
public class ResatApiController {
	
	@Autowired
	private RestTemplate rt;


	@GetMapping("/getDetailsFromUser")
	public ResponseEntity<?> getDetailsFromUser(){
		
		String api = "https://jsonplaceholder.typicode.com/users";
		
		RestTemplate rt = new RestTemplate();
		
		//get for object
		//String data = rt.getForObject(api, String.class);
		
		//get for entity
		ResponseEntity<String> entity = rt.getForEntity(api, String.class);
		
		//System.out.println(data);
		System.out.println(entity.getBody());
		System.out.println(entity.getStatusCodeValue());
		System.out.println(entity.getHeaders());
		
		//return new ResponseEntity(data, HttpStatus.OK);
		return new ResponseEntity(entity, HttpStatus.OK);
	}
	
	@PostMapping("/addUser")
	public ResponseEntity<?> addUserInApi(@RequestBody User user){
		String api = "http://localhost:5051/reg";
		
		String response = rt.postForObject(api, HttpMethod.POST, String.class);
		
		return new ResponseEntity(response, HttpStatus.OK);
	}
	
	@GetMapping("/getdatafromAPI")
	public ResponseEntity<?> getDetailsFromAPI() {
		
		String api = "http://localhost:5051/getUsingID/3";
		
		HttpHeaders hh = new HttpHeaders();

		HttpEntity<String> entity = new HttpEntity<String>(hh);

		ResponseEntity<String> exchange = rt.exchange(api, HttpMethod.GET, entity, String.class);

		return exchange;

	}

}

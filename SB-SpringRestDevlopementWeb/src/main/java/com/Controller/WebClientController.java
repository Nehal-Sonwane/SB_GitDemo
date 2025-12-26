package com.Controller;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

@RestController
public class WebClientController {
	
	@GetMapping("/webcall")
	public ResponseEntity<?> getCall(){
		
		System.out.println(" Sync Call: Starts");
		
		String api = "https://jsonplaceholder.typicode.com/posts";
		
		WebClient client = WebClient.create();
		
		String result =client.get().uri(api).retrieve().bodyToMono(String.class).block();
		
		System.out.println(result);
		
		System.out.println(" Sync Call: End");
		
		return new ResponseEntity(result, HttpStatus.OK);
		
	}
	
	@GetMapping("/webcallaysc")
	public ResponseEntity<?> getCallAysc(){
		
		System.out.println(" ASync Call: Starts");
		
		String api = "https://jsonplaceholder.typicode.com/posts";
		
		WebClient client = WebClient.create();
		
		client.get().uri(api).retrieve().bodyToMono(String.class).subscribe();
				
		System.out.println(" ASync Call: End");
		
		return new ResponseEntity("ok", HttpStatus.OK);		
		
		
	}
	
	@DeleteMapping("/webdeletecall")
	public ResponseEntity<?> deleteCall(){
		
		System.out.println(" Sync Call: Starts");
		
		String api = "http://localhost:5050/delSingId";
		
		WebClient client = WebClient.create();
		
		String result =client.delete().uri(api).retrieve().bodyToMono(String.class).block();
	
		System.out.println(" Sync Call: End");
		
		return new ResponseEntity(result, HttpStatus.OK);
		
	}
	


}

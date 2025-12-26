package com.Controller;

import org.springframework.boot.actuate.endpoint.annotation.Endpoint;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Endpoint(id = "cae")
public class CustomActuatorEndpoint {
	
	public String getInfo() {
		return "This is my Custom endpoint";
	}

}

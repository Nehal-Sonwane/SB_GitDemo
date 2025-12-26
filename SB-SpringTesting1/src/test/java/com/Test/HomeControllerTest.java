package com.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import com.controller.HomeController;
import com.userService.UserService;

@WebMvcTest(controllers = HomeController.class)
public class HomeControllerTest {
	
	@MockBean
	private UserService us;
	
	@Autowired
	private MockMvc mock;
	
	@Test
	public void testgetMsg() throws Exception{
		
		when(us.getCallFromService()).thenReturn("Done");
		
		MockHttpServletRequestBuilder request = MockMvcRequestBuilders.get("/Welcome");
		
		MvcResult result = mock.perform(request).andReturn();
		
		MockHttpServletResponse response = result.getResponse();
		
		int status = response.getStatus();
		
		assertEquals(200, status);
	}

}

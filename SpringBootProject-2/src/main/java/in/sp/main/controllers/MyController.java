package in.sp.main.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@ResponseBody
public class MyController {
	// This is a controller class that will handle HTTP requests and return responses.
	
	@GetMapping("/")
	public String printHello() {
		return "Hello, World!";
	}
	

}

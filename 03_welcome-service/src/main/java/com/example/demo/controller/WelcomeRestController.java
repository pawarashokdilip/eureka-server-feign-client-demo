package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeRestController {
	
	
	
	@GetMapping("/welcome")
	public String getWecomeMsg()
	{
		String msg="HI my name is AShok..!! ";
		return msg;
				
	}

}

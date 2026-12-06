package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.client.WelcomeFeignClient;

@RestController
public class greet_api {
	@Autowired
	private WelcomeFeignClient welcomeFeignClient;
	
	@GetMapping("/greet")
public String getGreetMsg()
{
	String welcomemsg=	welcomeFeignClient.getWecomeMsg();
	String  msg="good morning,";
	return msg+welcomemsg;
}
}

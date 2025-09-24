package com.example.demo;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.GetExchange;

@RequestMapping("/api/v1/jenkin")
@RestController
public class JenkinController {
	@GetExchange
	public String Welcome()
	{
		return "Welcome to Jenkin";
	}

}

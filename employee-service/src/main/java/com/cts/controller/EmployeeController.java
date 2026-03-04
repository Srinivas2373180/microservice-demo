package com.cts.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/emp")
public class EmployeeController {


	@GetMapping("/first")
	public String firstEndPoint()
	{
		return "Employee -frist End Point !";
	}


	@GetMapping("/second")
	public String secondEndPoint()
	{
		return "Employee -second End Point !";
	}

}
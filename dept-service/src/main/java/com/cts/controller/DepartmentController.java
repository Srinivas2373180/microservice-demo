package com.cts.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/dept")
public class DepartmentController
{

	@GetMapping("/first")
	public String firstEndPoint()
	{
		return "Department -frist End Point !";
	}


	@GetMapping("/second")
	public String secondEndPoint()
	{
		return "Department -second End Point !";
	}

}

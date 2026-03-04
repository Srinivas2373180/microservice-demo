package com.cts.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/job")

public class JobController {


	@GetMapping("/first")
	public String firstEndPoint()
	{
		return "Job  Controller -frist End Point !";
	}


	@GetMapping("/second")
	public String secondEndPoint()
	{
		return "Job Controller -second End Point !";
	}


}


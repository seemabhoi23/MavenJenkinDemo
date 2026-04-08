package com.example.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestRestController {

	@GetMapping("/getTestDemo")
	public String getTestDemo() {
		return "Maven + Jenkin Deployment Process";
	}
}

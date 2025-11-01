package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DummyController {
	@GetMapping("/public")
	public String hi() {
		return "Anyone can access this";
	}
	@GetMapping("/secure")
	public String hello() {
		return "Only users can access";
	}
	@GetMapping("/admin")
	public String admin() {
		return "Only admins can access";
	}
}

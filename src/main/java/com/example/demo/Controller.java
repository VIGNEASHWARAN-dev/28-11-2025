package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
	@Autowired
	Hotel h1;
	
	@GetMapping(value="/get/{id}")
	public DetailsTable getDetails(@PathVariable int id) {
		DetailsTable details = h1.getDetails(id);
		return details;
	}
}

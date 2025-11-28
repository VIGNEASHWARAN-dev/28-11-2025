package com.example.demo;

import org.springframework.stereotype.Service;

@Service
public interface Hotel {
	DetailsTable getDetails(int id);
}

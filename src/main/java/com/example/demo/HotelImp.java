package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class HotelImp implements Hotel{
	@Autowired
	Repository rep;
	@Override
	public DetailsTable getDetails(int id) {
		return rep.findById(id).orElse(null);
	}
}

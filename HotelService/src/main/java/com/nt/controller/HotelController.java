package com.nt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class HotelController {
	@Autowired RestTemplate restTemplate;

	@GetMapping("/bookhotel")
	public String bookingHotels() {
		
		String url = "http://localhost:9091/flightbooking";
			
		String flghtsUrl = restTemplate.getForObject(url, String.class);
		
		
		return "Welcome to 5 star Hotel at Pune...!" +flghtsUrl;
	}


}

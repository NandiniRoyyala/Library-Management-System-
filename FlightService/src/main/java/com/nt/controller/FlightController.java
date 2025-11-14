package com.nt.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FlightController {

	@GetMapping("/flightbooking")
	public String bookingFlights() {
		return "Booking Flights at Makemytrip............!";
	}
	

}

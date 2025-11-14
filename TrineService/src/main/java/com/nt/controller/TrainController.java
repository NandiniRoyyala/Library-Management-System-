package com.nt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.client.TrainFiegnClient;

@RestController
public class TrainController {
	@Autowired TrainFiegnClient trainFiegnClient;

	@GetMapping("/trainservice")
	public String trainBook() {
		
		String blinkSerDemo = trainFiegnClient.blinkSerDemo();
		
		return "Welcome to Ongole Simhapuri....!:" +blinkSerDemo;
	}

}

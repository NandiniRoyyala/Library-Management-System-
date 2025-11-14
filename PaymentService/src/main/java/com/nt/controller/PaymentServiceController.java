package com.nt.controller;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.modal.Booking;

@RestController
@RequestMapping("/payment")
public class PaymentServiceController {
	@PostMapping("/process")
	public Map<String,Object> processPayment(@RequestBody Booking booking){
		System.out.println("paymentservice:payment request received from redbus");
		
		System.out.println("passenger:"+booking.getPassenger());
		System.out.println("route:"+booking.getRoute());
		System.out.println("phone"+booking.getPhone());
		//step-1 sumalate payment success/failure
		boolean paymentSucess =true;
		
		//step-2 build json response
		Map<String,Object> response= new HashMap<>();
		if(paymentSucess) {
			response.put("status", "success");
			response.put("transactionId", "TXN" + System.currentTimeMillis());
			response.put("message", "Payment successful for " + booking.getPassenger());
			response.put("timestamp", LocalDateTime.now().toString());
		} else {
			response.put("status", "failed");
			response.put("message", "Payment failed for " + booking.getPassenger());
			response.put("timestamp", LocalDateTime.now().toString());
		}

		// Step 3: Log it
		System.err.println(" PaymentService Response: " + response);
		return response;
	}
	
		
	}
	



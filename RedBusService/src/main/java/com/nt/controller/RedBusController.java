package com.nt.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.nt.modal.Booking;

@RestController
@RequestMapping("/redbus")
public class RedBusController {

    private final RestTemplate rest = new RestTemplate();

    @PostMapping("/book") 
    public String postMethosName(@RequestBody Booking booking) {
        System.out.println("Redbus: booking created " + booking.getPassenger());
        
        // send this booking to phone service
        String phoneserviceUrl = "http://localhost:7072/payment/process";
        String response = rest.postForObject(phoneserviceUrl, booking, String.class);
        
        return "Redbus -> Booking sent to phoneService. Response: " + response;
       
        
    }
}

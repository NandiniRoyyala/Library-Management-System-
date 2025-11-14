package com.nt.controller;

import java.net.HttpURLConnection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.entity.Booking;
import com.nt.modal.Constants;
import com.nt.modal.ResponseMessege;
import com.nt.repository.BookingRepo;

@RestController
@RequestMapping("/booking")
public class BookingController {
	
	@Autowired
	private BookingRepo repo;
	@PostMapping("/created")
public ResponseEntity<ResponseMessege> createbooking(@RequestBody Booking booking){
	try {
		booking.setStatus("CREATED");
		repo.save(booking);
		System.out.println("Booking created;"+booking.getId());
	
	return ResponseEntity.ok(new ResponseMessege(HttpURLConnection.HTTP_OK,Constants.SUCCESS,"Booking created Succesfully",booking));
	}
	catch(Exception e) {
		return ResponseEntity.ok(new ResponseMessege(HttpURLConnection.HTTP_INTERNAL_ERROR,Constants.FAILED,"Error while created booking"));
		
	}
	
}
	public ResponseEntity<ResponseMessege> cancelbooking(@RequestBody Booking booking){
		try {
			booking.setStatus("CANCELLED");
			repo.save(booking);
			System.out.println("Booking cancelled");
			 return ResponseEntity.ok(new ResponseMessege(HttpURLConnection.HTTP_OK,Constants.SUCCESS,"Booking cancelled successfully",booking));
        } catch (Exception e) {
            return ResponseEntity.ok(new ResponseMessege(HttpURLConnection.HTTP_INTERNAL_ERROR,Constants.FAILED,"Error while cancelling booking"));
        }
    }

}

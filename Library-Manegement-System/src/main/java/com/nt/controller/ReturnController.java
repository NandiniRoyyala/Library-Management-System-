package com.nt.controller;

import java.net.HttpURLConnection;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.nt.entity.Return;
import com.nt.modal.ResponseMessege;
import com.nt.service.ReturnSevice;
import com.nt.utility.Constants;

@RestController
public class ReturnController {
	
	private ReturnSevice service;
	 @PostMapping("/savereturn")
	    public ResponseEntity<ResponseMessege> createReturn(@RequestBody Return ret) {
	        try {
	            Return saved = service.saveReturn(ret);
	            return ResponseEntity.ok(new ResponseMessege(
	                    HttpURLConnection.HTTP_CREATED,
	                    Constants.SUCCESS,
	                    "Book return saved successfully",
	                    saved));
	        } catch (Exception e) {
	            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                    .body(new ResponseMessege(HttpURLConnection.HTTP_INTERNAL_ERROR,
	                            Constants.FAILED, "Internal Server Error"));
	        }
	    }

}

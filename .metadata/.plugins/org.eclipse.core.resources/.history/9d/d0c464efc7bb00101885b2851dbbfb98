package com.nt.controller;

import java.net.HttpURLConnection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nt.entity.CartModule;
import com.nt.model.ResponseMessage;
import com.nt.service.Cartservice;
import com.nt.utility.Constants;

@RestController
public class CartController {
	@Autowired
	private Cartservice cartservice;
	public ResponseEntity<ResponseMessage> addToCart(@RequestParam Long custmerid, @RequestParam Long bookid, @RequestParam int quantity){
		try {
			
			CartModule addToCart   =cartservice.AddToCart(custmerid,bookid,quantity);
			if(addToCart!=null) {
				
				return ResponseEntity.status(HttpStatus.OK).body(new ResponseMessage(HttpURLConnection.HTTP_OK, Constants.SUCCESS, "item is added successfully"));
			}else {
		  
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "email and passowrd cannot be empty"));
			
			}

			 }catch (Exception e) {
				 return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED, "Internal server error"));
			}
		}
		 
		
	}



package com.nt.controller;

import java.net.HttpURLConnection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.nt.entity.Category;
import com.nt.modal.ResponseMessege;
import com.nt.service.CategoryService;
import com.nt.utility.Constants;

@RestController
public class CategoryController {
	@Autowired
	private CategoryService service;
	
	   @PostMapping("/savecategory")
	    public ResponseEntity<ResponseMessege> saveCategory(@RequestBody Category category) {
	        Category saved = service.saveCategory(category);
	        return ResponseEntity.ok(new ResponseMessege(
	                HttpURLConnection.HTTP_CREATED,
	                Constants.SUCCESS,
	                "Category saved successfully",
	                saved));
	    }

}

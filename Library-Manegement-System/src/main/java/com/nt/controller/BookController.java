package com.nt.controller;

import java.net.HttpURLConnection;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.nt.entity.Book;
import com.nt.modal.ResponseMessege;
import com.nt.service.BookService;
import com.nt.utility.Constants;
@RestController
public class BookController {
	@Autowired
    private	BookService service;
	
	@PostMapping("/savebooks")
	public ResponseEntity<ResponseMessege> createBooks(@RequestBody Book book) {
		 
		try {
			if (book.getTitle() == null || book.getTitle().isEmpty() ||
				    book.getAuthor() == null || book.getAuthor().isEmpty()) {

			
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessege(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "books name and title cannot be empty"));
		}
	  
		Book custmerSaveBooks = service.custmerSaveBooks(book);
		
		if(custmerSaveBooks!=null) {
	       return ResponseEntity.ok(new ResponseMessege(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS, "custmer  books save successfully", book));
		} else {
			 return ResponseEntity.ok(new ResponseMessege(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "custmer  books save Failed", book));
 
	       }

		 }catch (Exception e) {
			 return ResponseEntity.ok(new ResponseMessege(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED, "Internal server error"));
		}
	}
	 
	  @GetMapping("/getallbooks")
	    public ResponseEntity<ResponseMessege> getAllBooks() {
	        try {
	            List<Book> list = service.getAllBooks();
	            if (list.isEmpty()) {
	                return ResponseEntity.ok(new ResponseMessege(HttpURLConnection.HTTP_NO_CONTENT, Constants.FAILED,
	                        "No books found"));
	            }
	            return ResponseEntity.ok(new ResponseMessege(HttpURLConnection.HTTP_OK, Constants.SUCCESS,
	                    "Books retrieved successfully", list));
	        } catch (Exception e) {
	            return ResponseEntity.ok(new ResponseMessege(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED,
	                    "Internal server error"));
	        }
	    }
	  
	   @GetMapping("/getbook/{id}")
	    public ResponseEntity<ResponseMessege> getBookById(@PathVariable Long id) {
	        try {
	            Optional<Book> book = service.getBookById(id);
	            if (book.isPresent()) {
	                return ResponseEntity.ok(new ResponseMessege(HttpURLConnection.HTTP_OK, Constants.SUCCESS,
	                        "Book retrieved successfully", book.get()));
	            } else {
	                return ResponseEntity.ok(new ResponseMessege(HttpURLConnection.HTTP_NOT_FOUND, Constants.FAILED,
	                        "Book not found with ID: " + id));
	            }
	        } catch (Exception e) {
	            return ResponseEntity.ok(new ResponseMessege(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED,
	                    "Internal server error"));
	        }
	    }
	  
	   @PutMapping("/updatebook/{id}")
	    public ResponseEntity<ResponseMessege> updateBook(@PathVariable Long id, @RequestBody Book updatedBook) {
	        try {
	            Book book = service.updateBook(id, updatedBook);
	            if (book != null) {
	                return ResponseEntity.ok(new ResponseMessege(HttpURLConnection.HTTP_OK, Constants.SUCCESS,
	                        "Book updated successfully", book));
	            } else {
	                return ResponseEntity.ok(new ResponseMessege(HttpURLConnection.HTTP_NOT_FOUND, Constants.FAILED,
	                        "Book not found with ID: " + id));
	            }
	        } catch (Exception e) {
	            return ResponseEntity.ok(new ResponseMessege(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED,
	                    "Internal server error"));
	        }
	  
}
	   
	   @DeleteMapping("/deletebook/{id}")
	    public ResponseEntity<ResponseMessege> deleteBook(@PathVariable Long id) {
	        try {
	            boolean deleted = service.deleteBook(id);
	            if (deleted) {
	                return ResponseEntity.ok(new ResponseMessege(HttpURLConnection.HTTP_OK, Constants.SUCCESS,
	                        "Book deleted successfully"));
	            } else {
	                return ResponseEntity.ok(new ResponseMessege(HttpURLConnection.HTTP_NOT_FOUND, Constants.FAILED,
	                        "Book not found with ID: " + id));
	            }
	        } catch (Exception e) {
	            return ResponseEntity.ok(new ResponseMessege(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED,
	                    "Internal server error"));
	        }
	    }
}








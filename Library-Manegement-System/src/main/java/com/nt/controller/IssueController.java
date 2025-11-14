package com.nt.controller;

import java.net.HttpURLConnection;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.nt.entity.Issue;
import com.nt.modal.ResponseMessege;
import com.nt.service.IssueService;
import com.nt.utility.Constants;

@RestController
public class IssueController {
@Autowired
private IssueService service;
	
	@PostMapping("/saveissue")
    public ResponseEntity<ResponseMessege> createIssue(@RequestBody Issue issue) {
        try {
            Issue saved = service.saveIssue(issue);
            return ResponseEntity.ok(new ResponseMessege(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS,
                    "Issue created successfully", saved));
        } catch (Exception e) {
            return ResponseEntity.ok(new ResponseMessege(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED,
                    "Internal server error"));
        }
    }
	
	  @GetMapping("/getallissues")
	    public ResponseEntity<ResponseMessege> getAllIssues() {
	        try {
	            List<Issue> list = service.getAllIssues();
	            if (list.isEmpty()) {
	                return ResponseEntity.ok(new ResponseMessege(HttpURLConnection.HTTP_NO_CONTENT, Constants.FAILED,
	                        "No issues found"));
	            }
	            return ResponseEntity.ok(new ResponseMessege(HttpURLConnection.HTTP_OK, Constants.SUCCESS,
	                    "Issues retrieved successfully", list));
	        } catch (Exception e) {
	            return ResponseEntity.ok(new ResponseMessege(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED,
	                    "Internal server error"));
	        }
	  }
	  
	    @GetMapping("/getissue/{id}")
	    public ResponseEntity<ResponseMessege> getIssueById(@PathVariable Long id) {
	        try {
	            Optional<Issue> issue = service.getIssueById(id);
	            if (issue.isPresent()) {
	                return ResponseEntity.ok(new ResponseMessege(HttpURLConnection.HTTP_OK, Constants.SUCCESS,
	                        "Issue found", issue.get()));
	            } else {
	                return ResponseEntity.ok(new ResponseMessege(HttpURLConnection.HTTP_NOT_FOUND, Constants.FAILED,
	                        "Issue not found with ID: " + id));
	            }
	        } catch (Exception e) {
	            return ResponseEntity.ok(new ResponseMessege(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED,
	                    "Internal server error"));
	        }
	    }
	    
	    @PutMapping("/updateissue/{id}")
	    public ResponseEntity<ResponseMessege> updateIssue(@PathVariable Long id, @RequestBody Issue updatedIssue) {
	        try {
	            Issue issue = service.updateIssue(id, updatedIssue);
	            if (issue != null) {
	                return ResponseEntity.ok(new ResponseMessege(HttpURLConnection.HTTP_OK, Constants.SUCCESS,
	                        "Issue updated successfully", issue));
	            } else {
	                return ResponseEntity.ok(new ResponseMessege(HttpURLConnection.HTTP_NOT_FOUND, Constants.FAILED,
	                        "Issue not found with ID: " + id));
	            }
	        } catch (Exception e) {
	            return ResponseEntity.ok(new ResponseMessege(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED,
	                    "Internal server error"));
	        }
	    }
	    
	    @DeleteMapping("/deleteissue/{id}")
	    public ResponseEntity<ResponseMessege> deleteIssue(@PathVariable Long id) {
	        try {
	            boolean deleted = service.deleteIssue(id);
	            if (deleted) {
	                return ResponseEntity.ok(new ResponseMessege(HttpURLConnection.HTTP_OK, Constants.SUCCESS,
	                        "Issue deleted successfully"));
	            } else {
	                return ResponseEntity.ok(new ResponseMessege(HttpURLConnection.HTTP_NOT_FOUND, Constants.FAILED,
	                        "Issue not found with ID: " + id));
	            }
	        } catch (Exception e) {
	            return ResponseEntity.ok(new ResponseMessege(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED,
	                    "Internal server error"));
	        }
	    }
}

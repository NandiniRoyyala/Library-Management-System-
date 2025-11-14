package com.nt.serviceimpl;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.Issue;
import com.nt.repository.IssueRepository;
import com.nt.service.IssueService;
@Service
public class IssueServiceImpl implements IssueService {
@Autowired
private IssueRepository repo;
	@Override
	public Issue saveIssue(Issue issue) {
	     if (issue.getIssueDate() == null) {
	            issue.setIssueDate(LocalDate.now());
	        }

	        // Auto set due date if not provided (default: +10 days)
	        if (issue.getDueDate() == null) {
	            issue.setDueDate(issue.getIssueDate().plusDays(10));
	        }

	        issue.setStatus("Issued");
	        issue.setFineAmount(0.0);
	        return repo.save(issue);
	    }
	@Override
	public List<Issue> getAllIssues() {
		
	    return repo.findAll();
	    }
	@Override
	public Optional<Issue> getIssueById(Long id) {
	     return repo.findById(id);
	}
	@Override
	public Issue updateIssue(Long id, Issue updatedIssue) {
	
		        return repo.findById(id).map(existingIssue -> {

		            existingIssue.setBooId(updatedIssue.getBooId());
		            existingIssue.setIssueDate(updatedIssue.getIssueDate());
		            existingIssue.setDueDate(updatedIssue.getDueDate());
		            existingIssue.setReturnDate(updatedIssue.getReturnDate());
		            existingIssue.setStatus(updatedIssue.getStatus());

		            //  Fine calculation logic (₹10 per day after due date)
		            if (updatedIssue.getReturnDate() != null && updatedIssue.getDueDate() != null) {
		                long daysLate = ChronoUnit.DAYS.between(updatedIssue.getDueDate(), updatedIssue.getReturnDate());
		                if (daysLate > 0) {
		                    double fine = daysLate * 10.0; // ₹10 per day
		                    existingIssue.setFineAmount(fine);
		                } else {
		                    existingIssue.setFineAmount(0.0);
		                }
		            } else {
		                existingIssue.setFineAmount(0.0);
		            }

		            return repo.save(existingIssue);

		        }).orElse(null);
	}
	@Override
	public boolean deleteIssue(Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }

	}
	
	
	

	



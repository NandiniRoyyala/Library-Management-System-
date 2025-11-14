package com.nt.serviceimpl;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import org.springframework.beans.factory.annotation.Autowired;

import com.nt.entity.Return;
import com.nt.repository.ReturnRepository;
import com.nt.service.ReturnSevice;

public class ReturnServiceImpl implements ReturnSevice {
@Autowired
private ReturnRepository repo;
	@Override
	public Return saveReturn(Return ret) {
	      if (ret.getReturnDate() == null) {
	            ret.setReturnDate(LocalDate.now());
	        }

	        // Fine Calculation Example (₹10 per day late)
	        LocalDate dueDate = ret.getReturnDate().minusDays(10);
	        long daysLate = ChronoUnit.DAYS.between(dueDate, ret.getReturnDate());
	        double fine = daysLate > 0 ? daysLate * 10 : 0;

	        ret.setFineAmount(fine);
	        ret.setStatus(fine > 0 ? "Returned Late" : "Returned On Time");

	        return repo.save(ret);
	    }
	}



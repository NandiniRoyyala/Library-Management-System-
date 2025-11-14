package com.nt.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Booking {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
       private long id;
       private String customername;
       private double amount;
       private String status;
       private String email;
	   public long getId() {
		   return id;
	   }
	   public void setId(long id) {
		   this.id = id;
	   }
	   public String getCustomername() {
		   return customername;
	   }
	   public void setCustomername(String customername) {
		   this.customername = customername;
	   }
	   public double getAmount() {
		   return amount;
	   }
	   public void setAmount(double amount) {
		   this.amount = amount;
	   }
	   public String getStatus() {
		   return status;
	   }
	   public void setStatus(String status) {
		   this.status = status;
	   }
	   public String getEmail() {
		   return email;
	   }
	   public void setEmail(String email) {
		   this.email = email;
	   }
       
}

package com.nt.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name="CUSTOMER_RIGISTER")
public class UserRegister {
     @Id
     @GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
     @Column(name="FirstName")
	private String firstname;
     @Column(name="LastName")
	private String lastname;
     @Column(name="Email")
	private String email;
     @Column(name="PassWord")
	private Long password;
     @Column(name="Address")
	private String address;
	 public Long getId() {
		 return id;
	 }
	 public void setId(Long id) {
		 this.id = id;
	 }
	 public String getFirstname() {
		 return firstname;
	 }
	 public void setFirstname(String firstname) {
		 this.firstname = firstname;
	 }
	 public String getLastname() {
		 return lastname;
	 }
	 public void setLastname(String lastname) {
		 this.lastname = lastname;
	 }
	 public String getEmail() {
		 return email;
	 }
	 public void setEmail(String email) {
		 this.email = email;
	 }
	 public Long getPassword() {
		 return password;
	 }
	 public void setPassword(Long password) {
		 this.password = password;
	 }
	 public String getAddress() {
		 return address;
	 }
	 public void setAddress(String address) {
		 this.address = address;
	 }
	
	

}

package com.nt.model;

import lombok.AllArgsConstructor;
import lombok.Data;


@AllArgsConstructor
public class UserRequest {
	
	private String firstName;
	private String lastName;
	private String email;
	public UserRequest(String firstName2, String lastName2, String email2) {
		// TODO Auto-generated constructor stub
	}
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}

}

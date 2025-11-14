package com.nt.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Entity
@Table(name="STUDENT_REGISTER")
@NoArgsConstructor
@AllArgsConstructor
public class StudentRegister {
     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
     @Column(name="NAME")
	private String name;
     @Column(name="EMAIL")
	private String email;
     @Column(name="PASSWORD")
	private String password;
     @Column(name="COURSE")
	private String course;
     @Column(name="MARKS")
	private int marks;
     
 	@CreationTimestamp
 	@Column(name = "createdDate")
 	public LocalDateTime createdDate;
 	
 	
 	@UpdateTimestamp
 	@Column(name = "updatedDate")
 	public LocalDateTime updatedDate;


	public LocalDateTime getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(LocalDateTime createdDate) {
		this.createdDate = createdDate;
	}
	public LocalDateTime getUpdatedDate() {
		return updatedDate;
	}
	public void setUpdatedDate(LocalDateTime updatedDate) {
		this.updatedDate = updatedDate;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public int getMarks() {
		return marks;
	}
	public void setMarks(int marks) {
		this.marks = marks;
	}
	@Override
	public String toString() {
		return "StudentRegister [id=" + id + ", name=" + name + ", email=" + email + ", password=" + password
				+ ", course=" + course + ", marks=" + marks + ", createdDate=" + createdDate + ", updatedDate="
				+ updatedDate + "]";
	}
	
	
	

}

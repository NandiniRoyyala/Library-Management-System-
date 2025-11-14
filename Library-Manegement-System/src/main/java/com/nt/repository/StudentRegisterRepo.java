package com.nt.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nt.entity.StudentRegister;
import com.nt.modal.StudentRequestDto;

public interface StudentRegisterRepo extends JpaRepository<StudentRegister, Long> {

	StudentRegister findByEmailAndPassword(String email, String password);

	

}

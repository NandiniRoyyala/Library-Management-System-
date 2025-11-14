package com.nt.service;

import java.util.List;

import com.nt.entity.StudentRegister;
import com.nt.modal.StudentRequestDto;


public interface StudentRegisterService {

	

	StudentRegister insertUserRegister(StudentRequestDto studentRequestDto);

	StudentRegister findByEmailAndPassword(String email, String password);

	StudentRegister getUserRegisterDetails(Long id);

	List<StudentRegister> getAllUsersRegisterDetails();

}

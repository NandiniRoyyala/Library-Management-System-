package com.nt.serviceimpl;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.StudentRegister;
import com.nt.modal.StudentRequestDto;
import com.nt.repository.StudentRegisterRepo;
import com.nt.service.StudentRegisterService;

@Service
public class StudentRegisterServiceImpl implements StudentRegisterService {

    @Autowired
    private StudentRegisterRepo repo;

	
	@Override
	public StudentRegister insertUserRegister(StudentRequestDto studentRequestDto) {
 System.out.println("Before saving: " + studentRequestDto);
		 
		 StudentRegister studentRegister=new StudentRegister();
		 try {
			 studentRegister.setName(studentRequestDto.getName());
			 studentRegister.setEmail(studentRequestDto.getEmail());
			 studentRegister.setPassword(studentRequestDto.getPassword());
			 studentRegister.setMarks(studentRequestDto.getMarks());
			 studentRegister.setCourse(studentRequestDto.getCourse());
		 }catch(Exception e) {
			 e.printStackTrace();
			 
		 }
		 
	        repo.save(studentRegister);
	    

		return null;
	}

	@Override
	public StudentRegister findByEmailAndPassword(String email, String password) {
	    return repo.findByEmailAndPassword(email, password);
	}

	@Override
	public StudentRegister getUserRegisterDetails(Long id) {
	    return repo.findById(id).orElse(null);
	}

	@Override
	public List<StudentRegister> getAllUsersRegisterDetails() {
		List<StudentRegister> list = repo.findAll();
		 System.err.println("get the records from Database...............!");
		 return list;
		
	}
	
	
	}


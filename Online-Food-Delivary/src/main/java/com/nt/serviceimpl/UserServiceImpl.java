package com.nt.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.CustomerRegister;
import com.nt.repository.ICustomerRepo;
import com.nt.sevice.ICustomerService;

@Service
public class UserServiceImpl implements ICustomerService {
	@Autowired
	ICustomerRepo repo;

	@Autowired
	private UserRegisterRepo userRegisterRepo;

	@Override
	public String insertUserRegister(UserRegister userRegister) {
		
		userRegisterRepo.save(userRegister);
		
		return "save successfully";
	}

	

	



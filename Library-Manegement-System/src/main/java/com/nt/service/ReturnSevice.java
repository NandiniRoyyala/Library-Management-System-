package com.nt.service;

import org.springframework.stereotype.Service;

import com.nt.entity.Return;

@Service
public interface ReturnSevice {

	public Return saveReturn(Return ret);

}

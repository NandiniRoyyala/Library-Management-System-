package com.nt.service;

import org.springframework.stereotype.Service;

import com.nt.entity.Category;

@Service
public interface CategoryService {

	public Category saveCategory(Category category);
	

}

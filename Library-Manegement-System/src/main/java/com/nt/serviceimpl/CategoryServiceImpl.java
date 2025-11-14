package com.nt.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;

import com.nt.entity.Category;
import com.nt.repository.CategoryRepository;
import com.nt.service.CategoryService;

public class CategoryServiceImpl implements CategoryService{
	@Autowired
  private	CategoryRepository repo;

	@Override
	public Category saveCategory(Category category) {
	    return repo.save(category);
	    }
	}
	



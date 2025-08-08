package com.example.ErpPractice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ErpPractice.entity.CategoryMaster;
import com.example.ErpPractice.repository.CategoryRepo;

@Service
public class CategoryService {
	@Autowired
	CategoryRepo repo;
	
	public List<CategoryMaster> getAllCategories()
	{
		return repo.findAll();
	}
}

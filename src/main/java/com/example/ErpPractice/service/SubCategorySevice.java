package com.example.ErpPractice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ErpPractice.entity.SubCategoryMaster;
import com.example.ErpPractice.repository.SubCategoryRepo;

@Service
public class SubCategorySevice {
	@Autowired
	SubCategoryRepo repo;
	
	public List<SubCategoryMaster> getAllSubCategory()
	{
		return repo.findAll();
	}
}

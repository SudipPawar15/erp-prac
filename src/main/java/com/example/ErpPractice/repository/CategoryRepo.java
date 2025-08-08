package com.example.ErpPractice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ErpPractice.entity.CategoryMaster;
import com.example.ErpPractice.entity.ItemMaster;

public interface CategoryRepo extends JpaRepository<CategoryMaster, Integer> {
	
}

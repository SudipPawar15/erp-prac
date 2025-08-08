package com.example.ErpPractice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ErpPractice.entity.ItemMaster;
import com.example.ErpPractice.entity.SubCategoryMaster;

public interface SubCategoryRepo extends JpaRepository<SubCategoryMaster, Integer>{

}

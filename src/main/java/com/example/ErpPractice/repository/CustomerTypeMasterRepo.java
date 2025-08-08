package com.example.ErpPractice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.ErpPractice.entity.CustomerTypeMaster;

@Repository
public interface CustomerTypeMasterRepo extends JpaRepository<CustomerTypeMaster, Integer> {

}

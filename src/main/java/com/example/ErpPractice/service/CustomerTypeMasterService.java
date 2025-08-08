package com.example.ErpPractice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ErpPractice.entity.CustomerTypeMaster;
import com.example.ErpPractice.repository.CustomerTypeMasterRepo;

@Service
public class CustomerTypeMasterService {

	@Autowired
	CustomerTypeMasterRepo repo;
	
	public List<CustomerTypeMaster> getAllCustomerTypeMaster()
	{
		return repo.findAll();
	}
}

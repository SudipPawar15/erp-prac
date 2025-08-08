package com.example.ErpPractice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ErpPractice.entity.AdminBranchMaster;
import com.example.ErpPractice.entity.ManufacturerMaster;
import com.example.ErpPractice.repository.ManufacturerMasterRepo;

@Service
public class ManufacturerMasterService {

	@Autowired
	ManufacturerMasterRepo repo;
	
	public List<ManufacturerMaster> getAllManufacturer()
	{
		return repo.findAll();
	}
}

package com.example.ErpPractice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ErpPractice.entity.AdminBranchMaster;
import com.example.ErpPractice.entity.UnitMaster;
import com.example.ErpPractice.repository.UnitMasterRepo;

@Service
public class UnitMasterService {

	@Autowired
	UnitMasterRepo repo;
	
	public List<UnitMaster> getAllUnit()
	{
		return repo.findAll();
	}
}

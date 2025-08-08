package com.example.ErpPractice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ErpPractice.entity.AdminBranchMaster;
import com.example.ErpPractice.repository.AdminBranchMasterRepo;

@Service
public class AdminBranchMasterService {

	@Autowired
	AdminBranchMasterRepo repo;
	
	public List<AdminBranchMaster> getAllBranch()
	{
		return repo.findAll();
	}
}

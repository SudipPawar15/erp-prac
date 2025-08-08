package com.example.ErpPractice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ErpPractice.entity.AdminBranchMaster;
import com.example.ErpPractice.service.AdminBranchMasterService;

@RestController
@CrossOrigin("*")
public class AdminBranchMasterController {

	@Autowired
	AdminBranchMasterService service;
	
	@GetMapping("/getalladminbranchmasterjpa")
	public List<AdminBranchMaster> getAllBranch()
	{
		return service.getAllBranch();
	}
}

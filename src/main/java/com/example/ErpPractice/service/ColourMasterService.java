package com.example.ErpPractice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ErpPractice.entity.AdminBranchMaster;
import com.example.ErpPractice.entity.ColourMaster;
import com.example.ErpPractice.repository.ColourMasterRepo;

@Service
public class ColourMasterService {

	@Autowired
	ColourMasterRepo repo;
	
	public List<ColourMaster> getAllColours()
	{
		return repo.findAll();
	}
	
}

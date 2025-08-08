package com.example.ErpPractice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ErpPractice.DTO.AdminLoginUserProjection;
import com.example.ErpPractice.repository.AdminLoginUserMasterRepo;

@Service
public class AdminLoginUserMasterService {

	@Autowired
	AdminLoginUserMasterRepo repo;
	
	public List<AdminLoginUserProjection> getAllAdminLoginUser()
	{
		return repo.getAllAdminLoginUsers();
	}
}

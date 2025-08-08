package com.example.ErpPractice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ErpPractice.DTO.AdminLoginUserProjection;
import com.example.ErpPractice.service.AdminLoginUserMasterService;

@RestController
@CrossOrigin("*")
public class AdminLoginUserMasterController {

	@Autowired
	AdminLoginUserMasterService service;
	
	@GetMapping("/getalladminloginusermasterjpa")
	public List<AdminLoginUserProjection> getAllAdminLoginUserMaster()
	{
		return service.getAllAdminLoginUser();
	}
}

package com.example.ErpPractice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ErpPractice.entity.CustomerTypeMaster;
import com.example.ErpPractice.service.CustomerTypeMasterService;

@RestController
@CrossOrigin("*")
public class CustomerTypeMasterController {

	@Autowired
	CustomerTypeMasterService service;
	
	@GetMapping("/getallcustomertypemasterjpa")
	public List<CustomerTypeMaster> getAllCustomerType()
	{
		return service.getAllCustomerTypeMaster();
	}
}

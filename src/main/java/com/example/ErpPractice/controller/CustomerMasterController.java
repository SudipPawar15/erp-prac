package com.example.ErpPractice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.ErpPractice.DTO.CustomerMasterProjection;
import com.example.ErpPractice.entity.CustomerMaster;
import com.example.ErpPractice.service.CustomerMasterService;

@RestController
@CrossOrigin("*")
public class CustomerMasterController {

	@Autowired
	CustomerMasterService custService;
	
	@GetMapping("/getCustomers")
	public List<CustomerMasterProjection> getAllCust()
	{
		return custService.getAllCustomerNative();
	}
	
	@PostMapping("/saveCustomer")
	public void saveCustomer(@RequestBody CustomerMaster cust )
	{
		custService.saveCustomer(cust);
	}
	
	@PutMapping("/insertCustomer/{id}")
	public void insertCustomer(@PathVariable int id, @RequestBody CustomerMaster cust)
	{
		custService.updateCustomerNative(cust);
	}
	
	@DeleteMapping("/deleteCustomerBuId/{id}")
	public void deleteCustomerById(@PathVariable int id)
	{
		custService.deleteById(id);
	}
	
	@GetMapping("/getCustomerById/{id}")
	public CustomerMaster getCustomerById(@PathVariable int id)
	{
		return custService.getCustomerById(id);
	}
	
	@GetMapping("/customerCode")
	public String getCode()
	{
		return custService.getCode();
	}
}

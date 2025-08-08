package com.example.ErpPractice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.ErpPractice.entity.CityMaster;
import com.example.ErpPractice.service.CityMasterService;

@RestController
@CrossOrigin("*")
public class CityMasterController {

	@Autowired
	CityMasterService service;
	
	@GetMapping("/getallcitymasterjpa/{id}")
	public List<CityMaster> getAllCitiesBystate(@PathVariable int id)
	{
		return service.getAllCitiesByStateId(id);
	}
}

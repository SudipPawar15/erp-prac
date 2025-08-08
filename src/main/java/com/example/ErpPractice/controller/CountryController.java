package com.example.ErpPractice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ErpPractice.entity.CountryMaster;

import com.example.ErpPractice.service.CountryService;

@RestController
@CrossOrigin("*")
public class CountryController {

	@Autowired
	CountryService service;
	
	@GetMapping("/getAllCountries")
	public List<CountryMaster> getAllCountry()
	{
		return service.getAllCountries();
	}
}

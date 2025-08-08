package com.example.ErpPractice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ErpPractice.entity.CountryMaster;
import com.example.ErpPractice.repository.CountryRepo;

@Service
public class CountryService {

	@Autowired
	CountryRepo repo;
	
	public List<CountryMaster> getAllCountries()
	{
		return repo.getAllCountries();
	}
}

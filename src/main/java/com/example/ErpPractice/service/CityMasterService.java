package com.example.ErpPractice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ErpPractice.entity.CityMaster;
import com.example.ErpPractice.repository.CityRepository;

@Service
public class CityMasterService {

	@Autowired
	CityRepository repo;
	
	public List<CityMaster> getAllCitiesByStateId(int id)
	{
		return repo.getAllCitiesDataByState(id);
	}
}

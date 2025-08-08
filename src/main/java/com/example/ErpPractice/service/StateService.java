package com.example.ErpPractice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ErpPractice.entity.StateMaster;
import com.example.ErpPractice.repository.StateRepo;

@Service
public class StateService {

	@Autowired
	StateRepo repo;
	
	public List<StateMaster> getAllStatesByCountryId(int id)
	{
		return repo.getAllStatesByCountry(id);
	}
}

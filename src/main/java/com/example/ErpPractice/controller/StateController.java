package com.example.ErpPractice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.ErpPractice.entity.StateMaster;
import com.example.ErpPractice.service.StateService;

@RestController
@CrossOrigin("*")
public class StateController {

	@Autowired
	StateService service;
	
	@GetMapping("/getallstatemasterjpa/{id}")
	public List<StateMaster> getAllStatesByCountryId(@PathVariable int id)
	{
		return service.getAllStatesByCountryId(id);
	}
}

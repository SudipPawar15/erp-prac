package com.example.ErpPractice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ErpPractice.DTO.CustomerMasterProjection;
import com.example.ErpPractice.entity.CustomerMaster;
import com.example.ErpPractice.repository.CustomerMasterRepo;
import com.example.ErpPractice.repository.ItemMasterRepository;

@Service
public class CustomerMasterService {

	@Autowired
	CustomerMasterRepo repo;
	
	public List<CustomerMasterProjection> getAllCustomerNative()
	{
		return repo.getAllNative();
	}
	
	public void saveCustomer(CustomerMaster cust) {
	    repo.saveCustomer(
	        cust.getCustName(),
	        cust.getContactPerson(),
	        cust.getBranch(),
	        cust.getAddress1(),
	        cust.getAddress2(),
	        cust.getPinCode(),
	        cust.getEmailId(),
	        cust.getTelephone(),
	        cust.getMobile(),
	        cust.getFax(),
	        cust.getWebsite(),
	        cust.getGstIn(),
	        cust.getRemarks(),
	        cust.getUsername(),
	        cust.getLoginBranch(),
	        cust.getSystemEntryDate(),
	        cust.getCustomerTypeId(),
	        cust.getCityId(),
	        cust.getStateId(),
	        cust.getCountryId(),
	        cust.getBranchId(),
	        cust.getLoginUserId()
	    );
	}
	
	public void updateCustomerNative(CustomerMaster cust) {
	    repo.updateCustomer(
	        cust.getId(),
	        cust.getCustCode(),
	        cust.getCustName(),
	        cust.getContactPerson(),
	        cust.getBranch(),
	        cust.getAddress1(),
	        cust.getAddress2(),
	        cust.getPinCode(),
	        cust.getEmailId(),
	        cust.getTelephone(),
	        cust.getMobile(),
	        cust.getFax(),
	        cust.getWebsite(),
	        cust.getGstIn(),
	        cust.getRemarks(),
	        cust.getUsername(),
	        cust.getLoginBranch(),
	        cust.getSystemEntryDate(),
	        cust.getCustomerTypeId(),
	        cust.getCityId(),
	        cust.getStateId(),
	        cust.getCountryId(),
	        cust.getBranchId(),
	        cust.getLoginUserId()
	    );
	}

	
	public void deleteById(int id)
	{
		repo.deleteById(id);
	}
	
	public CustomerMaster getCustomerById(int id)
	{
		return repo.getCustomerById(id);
	}

	public String getCode()
	{
		return repo.getNextCode();
	}

}

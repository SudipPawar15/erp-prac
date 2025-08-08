package com.example.ErpPractice.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ErpPractice.DTO.ItemMasterProjection;
import com.example.ErpPractice.entity.ItemMaster;
import com.example.ErpPractice.repository.ItemMasterRepository;

@Service
public class ItemMasterServiceJPA  {
	
	@Autowired
	ItemMasterRepository repo;
	
	public List<ItemMaster> findAllJPA()
	{
		return repo.findAll();
	}
	
	public void deleteByIdJPA(int id)
	{
		repo.deleteById(id);
	}
	
	

	public void updateByJPA(ItemMaster item) {
	    
	    Optional<ItemMaster> optionalItem = repo.findById(item.getId());

	    if (optionalItem.isPresent()) {
	        ItemMaster itemToUpdate = optionalItem.get();

	        
	        itemToUpdate.setItemName(item.getItemName());
	        itemToUpdate.setMaterial(item.getMaterial());
	        itemToUpdate.setItemType(item.getItemType());
	        itemToUpdate.setItemSubType(item.getItemSubType());
	        itemToUpdate.setHsnCode(item.getHsnCode());
	        itemToUpdate.setGstRate(item.getGstRate());
	        itemToUpdate.setPurchaseCost(item.getPurchaseCost());
	        itemToUpdate.setSellingPrice(item.getSellingPrice());
	        itemToUpdate.setUsername(item.getUsername());
	        itemToUpdate.setLoginBranch(item.getLoginBranch());
	        itemToUpdate.setSystemEntryDate(item.getSystemEntryDate());
	        itemToUpdate.setRawMaterial(item.getRawMaterial());
	        itemToUpdate.setSubCategoryId(item.getSubCategoryId());
	        itemToUpdate.setManufacturerId(item.getManufacturerId());
	        itemToUpdate.setColourId(item.getColourId());
	        itemToUpdate.setUnitId(item.getUnitId());
	        itemToUpdate.setBranchId(item.getBranchId());
	        itemToUpdate.setCategoryId(item.getCategoryId());
	        itemToUpdate.setDrawingNo(item.getDrawingNo());
	        itemToUpdate.setSpecification(item.getSpecification());
	        itemToUpdate.setItemCode(item.getItemCode());

	        
	        repo.save(itemToUpdate);
	    } else {
	        throw new RuntimeException("Item with ID " + item.getId() + " not found.");
	    }
	}
	
	public void saveByJPA(ItemMaster item) {
	    repo.insertItem(
	        item.getItemName(),
	        item.getMaterial(),
	        item.getItemType(),
	        item.getItemSubType(),
	        item.getHsnCode(),
	        item.getGstRate(),
	        item.getPurchaseCost(),
	        item.getSellingPrice(),
	        item.getUsername(),
	        item.getLoginBranch(),
	        item.getSystemEntryDate(),
	        item.getRawMaterial(),
	        item.getSubCategoryId(),
	        item.getManufacturerId(),
	        item.getColourId(),
	        item.getUnitId(),
	        item.getBranchId(),
	        item.getCategoryId(),
	        item.getDrawingNo(),
	        item.getSpecification()
	    );
	}


	//JPANative
	
	public String getNextItemCode()
	{
		return repo.generateNextItemCode();
	}
	public List<ItemMasterProjection> getAllNative()
	{
		return repo.getAllNative();
	}
	
	 public void insertItem(ItemMaster item) {
	        repo.insertItem(
	            item.getItemName(),
	            item.getMaterial(),
	            item.getItemType(),
	            item.getItemSubType(),
	            item.getHsnCode(),
	            item.getGstRate(),
	            item.getPurchaseCost(),
	            item.getSellingPrice(),
	            item.getUsername(),
	            item.getLoginBranch(),
	            item.getSystemEntryDate(),
	            item.getRawMaterial(),
	            item.getSubCategoryId(),
	            item.getManufacturerId(),
	            item.getColourId(),
	            item.getUnitId(),
	            item.getBranchId(),
	            item.getCategoryId(),
	            item.getDrawingNo(),
	            item.getSpecification()
	        );
	 }
	 
	 public void deleteByIdNative(int id)
	 {
		 repo.deleteByIdNative(id);
	 }
	 
	 public void updateItemNative(ItemMaster item) {
		    repo.updateNativeJPA(
		        item.getId(),
		        item.getBranchId(),
		        item.getCategoryId(),
		        item.getColourId(),
		        item.getDrawingNo(),
		        item.getGstRate(),
		        item.getHsnCode(),
		        item.getItemCode(),
		        item.getItemName(),
		        item.getItemSubType(),
		        item.getItemType(),
		        item.getLoginBranch(),
		        item.getManufacturerId(),
		        item.getMaterial(),
		        item.getPurchaseCost(),
		        item.getRawMaterial(),
		        item.getSellingPrice(),
		        item.getSpecification(),
		        item.getSubCategoryId(),
		        item.getSystemEntryDate(),
		        item.getUnitId(),
		        item.getUsername()
		    );
		}
	 
	 //find if item exist
	 
	 public boolean itemExist(String itemName)
	 {
		 return repo.existsByItemName(itemName);
	 }
	 
	 

	 
	
}

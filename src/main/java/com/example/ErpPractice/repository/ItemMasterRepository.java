package com.example.ErpPractice.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.ErpPractice.DTO.ItemMasterProjection;
import com.example.ErpPractice.entity.ItemMaster;


import jakarta.transaction.Transactional;

public interface ItemMasterRepository extends JpaRepository<ItemMaster, Integer>{


	
	@Query(value = "CALL master_item_master_getAll()", nativeQuery = true)
	public List<ItemMasterProjection> getAllNative();
	
	@Query(value = "CALL master_item_master_generateNextItemCode()", nativeQuery = true)
	public String generateNextItemCode();
	
	 boolean existsByItemName(String itemName);
	
	
	 @Modifying
	    @Transactional
	    @Query(value = "CALL master_item_master_save(:itemName, :material, :itemType, :itemSubType, " +
	            ":hsnCode, :gstRate, :purchaseCost, :sellingPrice, :username, :loginBranch, :systemEntryDate, " +
	            ":rawMaterial, :subCategoryId, :manufacturerId, :colourId, :unitId, :branchId, :categoryId, :drawingNo, :specification)", 
	           nativeQuery = true)
	    void insertItem(
	            @Param("itemName") String itemName,
	            @Param("material") String material,
	            @Param("itemType") String itemType,
	            @Param("itemSubType") String itemSubType,
	            @Param("hsnCode") String hsnCode,
	            @Param("gstRate") Double gstRate,
	            @Param("purchaseCost") Double purchaseCost,
	            @Param("sellingPrice") Double sellingPrice,
	            @Param("username") String username,
	            @Param("loginBranch") String loginBranch,
	            @Param("systemEntryDate") String systemEntryDate,
	            @Param("rawMaterial") String rawMaterial,
	            @Param("subCategoryId") Integer subCategoryId,
	            @Param("manufacturerId") Integer manufacturerId,
	            @Param("colourId") Integer colourId,
	            @Param("unitId") Integer unitId,
	            @Param("branchId") Integer branchId,
	            @Param("categoryId") Integer categoryId,
	            @Param("drawingNo") String drawingNo,
	            @Param("specification") String specification
	    );
	 
	 @Query(value = "CALL master_item_master_deleteById(:id)", nativeQuery=true)
	 @Modifying
	 @Transactional
	 public void deleteByIdNative(int id);
	 
	 @Modifying
	 @Transactional
	 @Query(value = "CALL master_item_master_update(:id, :branchId, :categoryId, :colourId, :drawingNo, " +
	         ":gstRate, :hsnCode, :itemCode, :itemName, :itemSubType, :itemType, :loginBranch, " +
	         ":manufacturerId, :material, :purchaseCost, :rawMaterial, :sellingPrice, :specification, " +
	         ":subCategoryId, :systemEntryDate, :unitId, :username)", nativeQuery = true)
	 void updateNativeJPA(
	         @Param("id") int id,
	         @Param("branchId") int branchId,
	         @Param("categoryId") int categoryId,
	         @Param("colourId") int colourId,
	         @Param("drawingNo") String drawingNo,
	         @Param("gstRate") double gstRate,
	         @Param("hsnCode") String hsnCode,
	         @Param("itemCode") String itemCode,
	         @Param("itemName") String itemName,
	         @Param("itemSubType") String itemSubType,
	         @Param("itemType") String itemType,
	         @Param("loginBranch") String loginBranch,
	         @Param("manufacturerId") int manufacturerId,
	         @Param("material") String material,
	         @Param("purchaseCost") double purchaseCost,
	         @Param("rawMaterial") String rawMaterial,
	         @Param("sellingPrice") double sellingPrice,
	         @Param("specification") String specification,
	         @Param("subCategoryId") int subCategoryId,
	         @Param("systemEntryDate") String systemEntryDate,
	         @Param("unitId") int unitId,
	         @Param("username") String username
	 );

	 @Modifying
	 @Transactional
	 @Query(value = "CALL master_item_master_save(:itemName, :material, :itemType, :itemSubType, :hsnCode, " +
	         ":gstRate, :purchaseCost, :sellingPrice, :username, :loginBranch, :systemEntryDate, " +
	         ":rawMaterial, :subCategoryId, :manufacturerId, :colourId, :unitId, :branchId, :categoryId, " +
	         ":drawingNo, :specification)", nativeQuery = true)
	 void saveItem(
	         @Param("itemName") String itemName,
	         @Param("material") String material,
	         @Param("itemType") String itemType,
	         @Param("itemSubType") String itemSubType,
	         @Param("hsnCode") String hsnCode,
	         @Param("gstRate") double gstRate,
	         @Param("purchaseCost") double purchaseCost,
	         @Param("sellingPrice") double sellingPrice,
	         @Param("username") String username,
	         @Param("loginBranch") String loginBranch,
	         @Param("systemEntryDate") String systemEntryDate,
	         @Param("rawMaterial") String rawMaterial,
	         @Param("subCategoryId") int subCategoryId,
	         @Param("manufacturerId") int manufacturerId,
	         @Param("colourId") int colourId,
	         @Param("unitId") int unitId,
	         @Param("branchId") int branchId,
	         @Param("categoryId") int categoryId,
	         @Param("drawingNo") String drawingNo,
	         @Param("specification") String specification
	 );

}

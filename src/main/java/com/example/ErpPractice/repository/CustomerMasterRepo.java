package com.example.ErpPractice.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.ErpPractice.DTO.CustomerMasterProjection;
import com.example.ErpPractice.DTO.ItemMasterProjection;
import com.example.ErpPractice.entity.CustomerMaster;
import com.example.ErpPractice.entity.ItemMaster;

import jakarta.transaction.Transactional;

public interface CustomerMasterRepo extends JpaRepository<CustomerMaster, Integer> {

	@Query(value = "CALL master_customer_master_getAll()", nativeQuery = true)
	public List<CustomerMasterProjection> getAllNative();
	
	@Modifying
	@Transactional
	@Query(value = "CALL master_customer_master_save(:custName, :contactPerson, :branch, :address1, :address2, :pinCode, :emailId, :telephone, :mobile, :fax, :website, :gstIn, :remarks, :username, :loginBranch, :systemEntryDate, :customerTypeId, :cityId, :stateId, :countryId, :branchId, :loginUserId)", nativeQuery = true)
	void saveCustomer(
	    @Param("custName") String custName,
	    @Param("contactPerson") String contactPerson,
	    @Param("branch") String branch,
	    @Param("address1") String address1,
	    @Param("address2") String address2,
	    @Param("pinCode") int pinCode,
	    @Param("emailId") String emailId,
	    @Param("telephone") Long telephone,
	    @Param("mobile") Long mobile,
	    @Param("fax") String fax,
	    @Param("website") String website,
	    @Param("gstIn") String gstIn,
	    @Param("remarks") String remarks,
	    @Param("username") String username,
	    @Param("loginBranch") String loginBranch,
	    @Param("systemEntryDate") String systemEntryDate,
	    @Param("customerTypeId") int customerTypeId,
	    @Param("cityId") int cityId,
	    @Param("stateId") int stateId,
	    @Param("countryId") int countryId,
	    @Param("branchId") int branchId,
	    @Param("loginUserId") int loginUserId
	);
	
	@Modifying
	@Transactional
	@Query(value = "CALL master_customer_master_update(:id, :custCode, :custName, :contactPerson, :branch, :address1, :address2, :pinCode, :emailId, :telephone, :mobile, :fax, :website, :gstIn, :remarks, :username, :loginBranch, :systemEntryDate, :customerTypeId, :cityId, :stateId, :countryId, :branchId, :loginUserId)", nativeQuery = true)
	void updateCustomer(
	    @Param("id") int id,
	    @Param("custCode") String custCode,
	    @Param("custName") String custName,
	    @Param("contactPerson") String contactPerson,
	    @Param("branch") String branch,
	    @Param("address1") String address1,
	    @Param("address2") String address2,
	    @Param("pinCode") int pinCode,
	    @Param("emailId") String emailId,
	    @Param("telephone") Long telephone,
	    @Param("mobile") Long mobile,
	    @Param("fax") String fax,
	    @Param("website") String website,
	    @Param("gstIn") String gstIn,
	    @Param("remarks") String remarks,
	    @Param("username") String username,
	    @Param("loginBranch") String loginBranch,
	    @Param("systemEntryDate") String systemEntryDate,
	    @Param("customerTypeId") int customerTypeId,
	    @Param("cityId") int cityId,
	    @Param("stateId") int stateId,
	    @Param("countryId") int countryId,
	    @Param("branchId") int branchId,
	    @Param("loginUserId") int loginUserId
	);

	@Query(value = "CALL master_customer_master_getById(:id)", nativeQuery = true)
	CustomerMaster getCustomerById(@Param("id") int id);
	
	@Modifying
	@Transactional
	@Query(value = "CALL master_customer_master_deleteById( :p_id)",nativeQuery = true)
	void deleteById(@Param("p_id") int id);
	
	@Query(value ="CALL master_customer_master_generateNextCustCodeForJPA()",nativeQuery = true)
	String getNextCode();

	


}

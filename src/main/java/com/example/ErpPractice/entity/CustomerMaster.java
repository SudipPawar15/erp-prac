package com.example.ErpPractice.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "customer_master")

public class CustomerMaster {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "cust_code")
    private String custCode;

    @Column(name = "cust_name")
    private String custName;

    @Column(name = "contact_person")
    private String contactPerson;

    private String branch;
    private String address1;
    private String address2;

    @Column(name = "pin_code", nullable = false)
    private Integer pinCode;

    @Column(name = "email_id")
    private String emailId;

    private Long telephone;
    private Long mobile;
    private String fax;
    private String website;

    @Column(name = "gst_in")
    private String gstIn;

    private String remarks;
    private String username;

    @Column(name = "login_branch")
    private String loginBranch;

    @Column(name = "system_entry_date")
    private String systemEntryDate; // Consider changing to LocalDateTime if storing dates

    @Column(name = "customer_type_id")
    private Integer customerTypeId;

    @Column(name = "city_id")
    private Integer cityId;

    @Column(name = "state_id")
    private Integer stateId;

    @Column(name = "country_id")
    private Integer countryId;

    @Column(name = "branch_id")
    private Integer branchId;

    @Column(name = "login_user_id")
    private Integer loginUserId;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getCustCode() {
		return custCode;
	}

	public void setCustCode(String custCode) {
		this.custCode = custCode;
	}

	public String getCustName() {
		return custName;
	}

	public void setCustName(String custName) {
		this.custName = custName;
	}

	public String getContactPerson() {
		return contactPerson;
	}

	public void setContactPerson(String contactPerson) {
		this.contactPerson = contactPerson;
	}

	public String getBranch() {
		return branch;
	}

	public void setBranch(String branch) {
		this.branch = branch;
	}

	public String getAddress1() {
		return address1;
	}

	public void setAddress1(String address1) {
		this.address1 = address1;
	}

	public String getAddress2() {
		return address2;
	}

	public void setAddress2(String address2) {
		this.address2 = address2;
	}

	public Integer getPinCode() {
		return pinCode;
	}

	public void setPinCode(Integer pinCode) {
		this.pinCode = pinCode;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public Long getTelephone() {
		return telephone;
	}

	public void setTelephone(Long telephone) {
		this.telephone = telephone;
	}

	public Long getMobile() {
		return mobile;
	}

	public void setMobile(Long mobile) {
		this.mobile = mobile;
	}

	public String getFax() {
		return fax;
	}

	public void setFax(String fax) {
		this.fax = fax;
	}

	public String getWebsite() {
		return website;
	}

	public void setWebsite(String website) {
		this.website = website;
	}

	public String getGstIn() {
		return gstIn;
	}

	public void setGstIn(String gstIn) {
		this.gstIn = gstIn;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getLoginBranch() {
		return loginBranch;
	}

	public void setLoginBranch(String loginBranch) {
		this.loginBranch = loginBranch;
	}

	public String getSystemEntryDate() {
		return systemEntryDate;
	}

	public void setSystemEntryDate(String systemEntryDate) {
		this.systemEntryDate = systemEntryDate;
	}

	public Integer getCustomerTypeId() {
		return customerTypeId;
	}

	public void setCustomerTypeId(Integer customerTypeId) {
		this.customerTypeId = customerTypeId;
	}

	public Integer getCityId() {
		return cityId;
	}

	public void setCityId(Integer cityId) {
		this.cityId = cityId;
	}

	public Integer getStateId() {
		return stateId;
	}

	public void setStateId(Integer stateId) {
		this.stateId = stateId;
	}

	public Integer getCountryId() {
		return countryId;
	}

	public void setCountryId(Integer countryId) {
		this.countryId = countryId;
	}

	public Integer getBranchId() {
		return branchId;
	}

	public void setBranchId(Integer branchId) {
		this.branchId = branchId;
	}

	public Integer getLoginUserId() {
		return loginUserId;
	}

	public void setLoginUserId(Integer loginUserId) {
		this.loginUserId = loginUserId;
	}

	public CustomerMaster(Integer id, String custCode, String custName, String contactPerson, String branch,
			String address1, String address2, Integer pinCode, String emailId, Long telephone, Long mobile, String fax,
			String website, String gstIn, String remarks, String username, String loginBranch, String systemEntryDate,
			Integer customerTypeId, Integer cityId, Integer stateId, Integer countryId, Integer branchId,
			Integer loginUserId) {
		super();
		this.id = id;
		this.custCode = custCode;
		this.custName = custName;
		this.contactPerson = contactPerson;
		this.branch = branch;
		this.address1 = address1;
		this.address2 = address2;
		this.pinCode = pinCode;
		this.emailId = emailId;
		this.telephone = telephone;
		this.mobile = mobile;
		this.fax = fax;
		this.website = website;
		this.gstIn = gstIn;
		this.remarks = remarks;
		this.username = username;
		this.loginBranch = loginBranch;
		this.systemEntryDate = systemEntryDate;
		this.customerTypeId = customerTypeId;
		this.cityId = cityId;
		this.stateId = stateId;
		this.countryId = countryId;
		this.branchId = branchId;
		this.loginUserId = loginUserId;
	}

	public CustomerMaster() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
}

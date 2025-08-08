package com.example.ErpPractice.DTO;



public interface CustomerMasterProjection {
    Integer getId();
    String getCustCode();
    String getCustName();
    String getContactPerson();
    String getBranch();
    String getAddress1();
    String getAddress2();
    Integer getPinCode();
    String getEmailId();
    Long getTelephone();
    Long getMobile();
    String getFax();
    String getWebsite();
    String getGstIn();
    String getRemarks();
    String getUsername();
    String getLoginBranch();
    String getSystemEntryDate(); // use Date if your entity uses Date

    Integer getCustomerTypeId();
    Integer getCountryId();
    Integer getStateId();
    Integer getCityId();
    Integer getBranchId();
    Integer getLoginUserId();

    // Joined fields
    String getCountryName();
    String getStateName();
    String getCityName();
    String getBranchName();
    String getUserName();
    String getCustomerType();
}

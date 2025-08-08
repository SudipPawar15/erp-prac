package com.example.ErpPractice.DTO;



public interface AdminLoginUserProjection {
    Integer getLoginUserId();
    String getUserName();
    String getPassword();
    Boolean getIsActive();
    Integer getRoleid();
    Integer getEmployeeId();
    Integer getBranchId();
    String getSystemEntryDate();
    Boolean getIsLoggedin();
    String getBranchName();
    String getRoleName();
    String getEmployeeName();
}


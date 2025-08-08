package com.example.ErpPractice.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.ErpPractice.DTO.AdminLoginUserProjection;
import com.example.ErpPractice.entity.AdminLoginUserMaster;

@Repository
public interface AdminLoginUserMasterRepo extends JpaRepository<AdminLoginUserMaster, Integer>{

	@Query(value = "CALL admin_login_user_master_getAll()", nativeQuery = true)
    List<AdminLoginUserProjection> getAllAdminLoginUsers();
	
}

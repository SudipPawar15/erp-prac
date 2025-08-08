package com.example.ErpPractice.repository;

import java.util.List;

import org.springframework.boot.autoconfigure.data.jpa.JpaRepositoriesAutoConfiguration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.ErpPractice.entity.CountryMaster;

public interface CountryRepo extends JpaRepository<CountryMaster, Integer>{
	@Query(value = "CALL getAllCountryData()", nativeQuery = true)
    List<CountryMaster> getAllCountries();
}

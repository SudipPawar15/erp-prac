package com.example.ErpPractice.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.ErpPractice.entity.CityMaster;

@Repository
public interface CityRepository extends JpaRepository<CityMaster, Integer> {
	@Query(value = "CALL getAllCitiesDataByState(:stateId)", nativeQuery = true)
    List<CityMaster> getAllCitiesDataByState(@Param("stateId") int stateId);
}

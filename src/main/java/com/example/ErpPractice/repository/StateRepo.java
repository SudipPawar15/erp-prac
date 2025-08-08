package com.example.ErpPractice.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.ErpPractice.entity.StateMaster;

@Repository
public interface StateRepo extends JpaRepository<StateMaster, Integer> {

	  @Query(value = "CALL getAllStateDataByCountry(:countryId)", nativeQuery = true)
	    List<StateMaster> getAllStatesByCountry(@Param("countryId") int countryId);
}

package com.coursefinder.repository;

import com.coursefinder.entity.City;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CityRepository extends JpaRepository<City, Long> {
	
	List<City> findByStateId(Long stateId);

	List<City> findByState_StateName(String stateName);
}

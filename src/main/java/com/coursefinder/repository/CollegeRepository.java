package com.coursefinder.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.coursefinder.entity.College;

import java.util.List;

@Repository
public interface CollegeRepository extends JpaRepository<College, Long> {

	@Query("SELECT c FROM College c WHERE " + "(:state IS NULL OR c.state = :state) AND "
			+ "(:city IS NULL OR c.city = :city) AND "
			+ "(:collegeName IS NULL OR LOWER(c.collegeName) LIKE LOWER(CONCAT('%', :collegeName, '%')))")
	Page<College> findCollegesByCriteria(@Param("state") String state, @Param("city") String city,
			@Param("collegeName") String collegeName, Pageable pageable);

	@Query("SELECT c FROM College c WHERE c.state = :state ORDER BY c.ranking ASC")
	List<College> findTopRankedCollegesByState(@Param("state") String state, Pageable pageable);

	List<College> findByStateOrderByRankingAsc(String state);

	List<College> findByCity(String city);
}

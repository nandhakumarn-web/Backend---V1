package com.coursefinder.repository;

import com.coursefinder.entity.Application;
import com.coursefinder.enums.ApplicationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {
	
	List<Application> findByStudentId(Long studentId);

	List<Application> findByCollegeId(Long collegeId);

	List<Application> findByStatus(ApplicationStatus status);

	List<Application> findByStudentIdAndStatus(Long studentId, ApplicationStatus status);
}

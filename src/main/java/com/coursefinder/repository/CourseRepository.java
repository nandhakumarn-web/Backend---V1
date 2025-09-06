package com.coursefinder.repository;

import com.coursefinder.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
	List<Course> findByCategory(String category);

	List<Course> findByCollegeId(Long collegeId);

	@Query("SELECT c FROM Course c WHERE LOWER(c.courseName) LIKE LOWER(CONCAT('%', :courseName, '%'))")
	List<Course> findByCourseNameContaining(@Param("courseName") String courseName);
}
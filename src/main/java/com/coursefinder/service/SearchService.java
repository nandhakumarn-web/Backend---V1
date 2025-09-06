package com.coursefinder.service;

import com.coursefinder.entity.College;
import com.coursefinder.entity.Course;
import com.coursefinder.repository.CollegeRepository;
import com.coursefinder.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SearchService {

	@Autowired
	private CollegeRepository collegeRepository;

	@Autowired
	private CourseRepository courseRepository;

	public Page<College> searchColleges(String state, String city, String collegeName, String courseName, int page,
			int size) {
		Pageable pageable = PageRequest.of(page, size);

		// Basic search by college criteria
		Page<College> colleges = collegeRepository.findCollegesByCriteria(state, city, collegeName, pageable);

		// If course name is specified, filter colleges that offer this course
		if (courseName != null && !courseName.trim().isEmpty()) {
			List<Course> courses = courseRepository.findByCourseNameContaining(courseName);
			// Additional filtering logic can be implemented here
		}

		return colleges;
	}

	public List<Course> searchCourses(String courseName, String category) {
		if (courseName != null && !courseName.trim().isEmpty()) {
			return courseRepository.findByCourseNameContaining(courseName);
		} else if (category != null && !category.trim().isEmpty()) {
			return courseRepository.findByCategory(category);
		}
		return courseRepository.findAll();
	}
}

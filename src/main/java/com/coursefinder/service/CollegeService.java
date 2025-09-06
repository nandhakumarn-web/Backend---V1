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
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CollegeService {

	@Autowired
	private CollegeRepository collegeRepository;

	@Autowired
	private CourseRepository courseRepository;

	public College saveCollege(College college) {
		return collegeRepository.save(college);
	}

	public Optional<College> getCollegeById(Long id) {
		return collegeRepository.findById(id);
	}

	public List<College> getAllColleges() {
		return collegeRepository.findAll();
	}

	public Page<College> searchColleges(String state, String city, String collegeName, int page, int size) {
		Pageable pageable = PageRequest.of(page, size);
		return collegeRepository.findCollegesByCriteria(state, city, collegeName, pageable);
	}

	public List<College> getTopRankedColleges(String state, int limit) {
		Pageable pageable = PageRequest.of(0, limit);
		return collegeRepository.findTopRankedCollegesByState(state, pageable);
	}

	public List<College> getCollegesByState(String state) {
		return collegeRepository.findByStateOrderByRankingAsc(state);
	}

	public List<College> getCollegesByCity(String city) {
		return collegeRepository.findByCity(city);
	}

	public List<Course> getCoursesByCollege(Long collegeId) {
		return courseRepository.findByCollegeId(collegeId);
	}

	public void deleteCollege(Long id) {
		collegeRepository.deleteById(id);
	}

	public Page<College> getAllCollegesPaginated(int page, int size) {
		Pageable pageable = PageRequest.of(page, size);
		return collegeRepository.findAll(pageable);
	}
}

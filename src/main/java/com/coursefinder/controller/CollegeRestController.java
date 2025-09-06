package com.coursefinder.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.coursefinder.dto.ApiResponse;
import com.coursefinder.dto.CollegeSearchDto;
import com.coursefinder.entity.College;
import com.coursefinder.entity.Course;
import com.coursefinder.service.CollegeService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/colleges")
@Tag(name = "College", description = "College information endpoints")
@CrossOrigin(origins = "*")
public class CollegeRestController {

	@Autowired
	private CollegeService collegeService;

	@GetMapping
	@Operation(summary = "Get all colleges", description = "Get paginated list of all colleges")
	public ResponseEntity<ApiResponse<Page<College>>> getAllColleges(@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size) {
		try {
			Page<College> colleges = collegeService.getAllCollegesPaginated(page, size);
			return ResponseEntity.ok(ApiResponse.success("Colleges retrieved successfully", colleges));
		} catch (Exception e) {
			return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
		}
	}

	@GetMapping("/{id}")
	@Operation(summary = "Get college details", description = "Get detailed information about a college")
	public ResponseEntity<ApiResponse<College>> getCollegeDetails(@PathVariable Long id) {
		try {
			College college = collegeService.getCollegeById(id)
					.orElseThrow(() -> new RuntimeException("College not found"));
			return ResponseEntity.ok(ApiResponse.success("College details retrieved successfully", college));
		} catch (Exception e) {
			return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
		}
	}

	@GetMapping("/{id}/courses")
	@Operation(summary = "Get college courses", description = "Get all courses offered by a college")
	public ResponseEntity<ApiResponse<List<Course>>> getCollegeCourses(@PathVariable Long id) {
		try {
			List<Course> courses = collegeService.getCoursesByCollege(id);
			return ResponseEntity.ok(ApiResponse.success("Courses retrieved successfully", courses));
		} catch (Exception e) {
			return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
		}
	}

	@PostMapping("/search")
	@Operation(summary = "Search colleges", description = "Search colleges by various criteria")
	public ResponseEntity<ApiResponse<Page<College>>> searchColleges(@RequestBody CollegeSearchDto searchDto) {
		try {
			Page<College> colleges = collegeService.searchColleges(searchDto.getState(), searchDto.getCity(),
					searchDto.getCollegeName(), searchDto.getPage(), searchDto.getSize());
			return ResponseEntity.ok(ApiResponse.success("Search completed successfully", colleges));
		} catch (Exception e) {
			return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
		}
	}

	@GetMapping("/top-ranked")
	@Operation(summary = "Get top ranked colleges", description = "Get top ranked colleges by state")
	public ResponseEntity<ApiResponse<List<College>>> getTopRankedColleges(@RequestParam String state,
			@RequestParam(defaultValue = "10") int limit) {
		try {
			List<College> colleges = collegeService.getTopRankedColleges(state, limit);
			return ResponseEntity.ok(ApiResponse.success("Top ranked colleges retrieved successfully", colleges));
		} catch (Exception e) {
			return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
		}
	}

	@GetMapping("/by-state/{state}")
	@Operation(summary = "Get colleges by state", description = "Get all colleges in a specific state")
	public ResponseEntity<ApiResponse<List<College>>> getCollegesByState(@PathVariable String state) {
		try {
			List<College> colleges = collegeService.getCollegesByState(state);
			return ResponseEntity.ok(ApiResponse.success("Colleges retrieved successfully", colleges));
		} catch (Exception e) {
			return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
		}
	}
}

package com.coursefinder.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.coursefinder.dto.ApiResponse;
import com.coursefinder.entity.College;
import com.coursefinder.entity.Course;
import com.coursefinder.service.SearchService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/search")
@Tag(name = "Search", description = "Search functionality endpoints")
@CrossOrigin(origins = "*")
public class SearchRestController {

	@Autowired
	private SearchService searchService;

	@GetMapping("/colleges")
	@Operation(summary = "Advanced college search", description = "Search colleges with multiple criteria")
	public ResponseEntity<ApiResponse<Page<College>>> searchColleges(@RequestParam(required = false) String state,
			@RequestParam(required = false) String city, @RequestParam(required = false) String collegeName,
			@RequestParam(required = false) String courseName, @RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size) {
		try {
			Page<College> colleges = searchService.searchColleges(state, city, collegeName, courseName, page, size);
			return ResponseEntity.ok(ApiResponse.success("Search completed successfully", colleges));
		} catch (Exception e) {
			return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
		}
	}

	@GetMapping("/courses")
	@Operation(summary = "Search courses", description = "Search courses by name or category")
	public ResponseEntity<ApiResponse<List<Course>>> searchCourses(@RequestParam(required = false) String courseName,
			@RequestParam(required = false) String category) {
		try {
			List<Course> courses = searchService.searchCourses(courseName, category);
			return ResponseEntity.ok(ApiResponse.success("Courses retrieved successfully", courses));
		} catch (Exception e) {
			return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
		}
	}

	@GetMapping("/suggestions")
	@Operation(summary = "Get search suggestions", description = "Get search suggestions for colleges and courses")
	public ResponseEntity<ApiResponse<Object>> getSearchSuggestions(@RequestParam String query) {
		try {
			// Implementation for search suggestions
			return ResponseEntity.ok(ApiResponse.success("Suggestions retrieved successfully", null));
		} catch (Exception e) {
			return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
		}
	}
}

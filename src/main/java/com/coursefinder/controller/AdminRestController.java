package com.coursefinder.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.coursefinder.dto.ApiResponse;
import com.coursefinder.entity.Application;
import com.coursefinder.entity.College;
import com.coursefinder.entity.Course;
import com.coursefinder.enums.ApplicationStatus;
import com.coursefinder.service.ApplicationService;
import com.coursefinder.service.CollegeService;
import com.coursefinder.service.CourseService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/admin")
@Tag(name = "Admin", description = "Admin management endpoints")
@SecurityRequirement(name = "bearerAuth")
@PreAuthorize("hasRole('ADMIN')")
@CrossOrigin(origins = "*")
public class AdminRestController {

	@Autowired
	private CollegeService collegeService;

	@Autowired
	private CourseService courseService;

	@Autowired
	private ApplicationService applicationService;

	// ========== COLLEGE MANAGEMENT ==========

	@PostMapping("/colleges")
	@Operation(summary = "Add new college", description = "Add a new college to the system")
	public ResponseEntity<ApiResponse<College>> addCollege(@Valid @RequestBody College college) {
		try {
			College savedCollege = collegeService.saveCollege(college);
			return ResponseEntity.status(HttpStatus.CREATED)
					.body(ApiResponse.success("College added successfully", savedCollege));
		} catch (Exception e) {
			return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
		}
	}

	@PutMapping("/colleges/{id}")
	@Operation(summary = "Update college", description = "Update college information")
	public ResponseEntity<ApiResponse<College>> updateCollege(@PathVariable Long id,
			@Valid @RequestBody College college) {
		try {
			College existingCollege = collegeService.getCollegeById(id)
					.orElseThrow(() -> new RuntimeException("College not found"));

			college.setId(id);
			College updatedCollege = collegeService.saveCollege(college);
			return ResponseEntity.ok(ApiResponse.success("College updated successfully", updatedCollege));
		} catch (Exception e) {
			return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
		}
	}

	@DeleteMapping("/colleges/{id}")
	@Operation(summary = "Delete college", description = "Delete a college from the system")
	public ResponseEntity<ApiResponse<Void>> deleteCollege(@PathVariable Long id) {
		try {
			collegeService.deleteCollege(id);
			return ResponseEntity.ok(ApiResponse.success("College deleted successfully", null));
		} catch (Exception e) {
			return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
		}
	}

	// ========== COURSE MANAGEMENT ==========

	@PostMapping("/courses")
	@Operation(summary = "Add new course", description = "Add a new course to a college")
	public ResponseEntity<ApiResponse<Course>> addCourse(@Valid @RequestBody Course course) {
		try {
			Course savedCourse = courseService.saveCourse(course);
			return ResponseEntity.status(HttpStatus.CREATED)
					.body(ApiResponse.success("Course added successfully", savedCourse));
		} catch (Exception e) {
			return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
		}
	}

	@PutMapping("/courses/{id}")
	@Operation(summary = "Update course", description = "Update course information")
	public ResponseEntity<ApiResponse<Course>> updateCourse(@PathVariable Long id, @Valid @RequestBody Course course) {
		try {
			course.setId(id);
			Course updatedCourse = courseService.saveCourse(course);
			return ResponseEntity.ok(ApiResponse.success("Course updated successfully", updatedCourse));
		} catch (Exception e) {
			return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
		}
	}

	@DeleteMapping("/courses/{id}")
	@Operation(summary = "Delete course", description = "Delete a course from the system")
	public ResponseEntity<ApiResponse<Void>> deleteCourse(@PathVariable Long id) {
		try {
			courseService.deleteCourse(id);
			return ResponseEntity.ok(ApiResponse.success("Course deleted successfully", null));
		} catch (Exception e) {
			return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
		}
	}

	// ========== APPLICATION MANAGEMENT ==========

	@GetMapping("/applications")
	@Operation(summary = "Get all applications", description = "Get all student applications")
	public ResponseEntity<ApiResponse<List<Application>>> getAllApplications() {
		try {
			List<Application> applications = applicationService.getAllApplications();
			return ResponseEntity.ok(ApiResponse.success("Applications retrieved successfully", applications));
		} catch (Exception e) {
			return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
		}
	}

	@PutMapping("/applications/{id}/status")
	@Operation(summary = "Update application status", description = "Update the status of a student application")
	public ResponseEntity<ApiResponse<Application>> updateApplicationStatus(@PathVariable Long id,
			@RequestParam ApplicationStatus status) {
		try {
			Application updatedApplication = applicationService.updateApplicationStatus(id, status);
			return ResponseEntity
					.ok(ApiResponse.success("Application status updated successfully", updatedApplication));
		} catch (Exception e) {
			return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
		}
	}

	@GetMapping("/applications/pending")
	@Operation(summary = "Get pending applications", description = "Get all pending applications")
	public ResponseEntity<ApiResponse<List<Application>>> getPendingApplications() {
		try {
			List<Application> applications = applicationService.getApplicationsByStatus(ApplicationStatus.PENDING);
			return ResponseEntity.ok(ApiResponse.success("Pending applications retrieved successfully", applications));
		} catch (Exception e) {
			return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
		}
	}
}

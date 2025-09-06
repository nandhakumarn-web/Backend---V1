package com.coursefinder.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.coursefinder.dto.ApiResponse;
import com.coursefinder.entity.Application;
import com.coursefinder.entity.Student;
import com.coursefinder.service.ApplicationService;
import com.coursefinder.service.StudentService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/students")
@Tag(name = "Student", description = "Student management endpoints")
@SecurityRequirement(name = "bearerAuth")
@CrossOrigin(origins = "*")
public class StudentRestController {

	@Autowired
	private StudentService studentService;

	@Autowired
	private ApplicationService applicationService;

	@GetMapping("/profile")
	@Operation(summary = "Get student profile", description = "Get current student profile")
	public ResponseEntity<ApiResponse<Student>> getProfile(Authentication authentication) {
		try {
			Student student = studentService.findByUsername(authentication.getName())
					.orElseThrow(() -> new RuntimeException("Student not found"));

			// Remove password from response
			student.setPassword(null);

			return ResponseEntity.ok(ApiResponse.success("Profile retrieved successfully", student));
		} catch (Exception e) {
			return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
		}
	}

	@PutMapping("/profile")
	@Operation(summary = "Update student profile", description = "Update current student profile")
	public ResponseEntity<ApiResponse<Student>> updateProfile(@Valid @RequestBody Student studentUpdate,
			Authentication authentication) {
		try {
			Student existingStudent = studentService.findByUsername(authentication.getName())
					.orElseThrow(() -> new RuntimeException("Student not found"));

			// Update only allowed fields
			existingStudent.setFirstName(studentUpdate.getFirstName());
			existingStudent.setLastName(studentUpdate.getLastName());
			existingStudent.setDateOfBirth(studentUpdate.getDateOfBirth());
			existingStudent.setQualification(studentUpdate.getQualification());
			existingStudent.setDepartment(studentUpdate.getDepartment());
			existingStudent.setCourse(studentUpdate.getCourse());
			existingStudent.setCity(studentUpdate.getCity());
			existingStudent.setState(studentUpdate.getState());

			Student updatedStudent = studentService.updateStudent(existingStudent);
			updatedStudent.setPassword(null);

			return ResponseEntity.ok(ApiResponse.success("Profile updated successfully", updatedStudent));
		} catch (Exception e) {
			return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
		}
	}

	@GetMapping("/applications")
	@Operation(summary = "Get student applications", description = "Get all applications for current student")
	public ResponseEntity<ApiResponse<List<Application>>> getApplications(Authentication authentication) {
		try {
			Student student = studentService.findByUsername(authentication.getName())
					.orElseThrow(() -> new RuntimeException("Student not found"));

			List<Application> applications = applicationService.getApplicationsByStudent(student.getId());

			return ResponseEntity.ok(ApiResponse.success("Applications retrieved successfully", applications));
		} catch (Exception e) {
			return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
		}
	}

	@PostMapping("/applications")
	@Operation(summary = "Submit application", description = "Submit application to college")
	public ResponseEntity<ApiResponse<Application>> submitApplication(@RequestParam Long collegeId,
			@RequestParam Long courseId, @RequestParam(required = false) String notes, Authentication authentication) {
		try {
			Student student = studentService.findByUsername(authentication.getName())
					.orElseThrow(() -> new RuntimeException("Student not found"));

			Application application = applicationService.submitApplication(student.getId(), collegeId, courseId, notes);

			return ResponseEntity.ok(ApiResponse.success("Application submitted successfully", application));
		} catch (Exception e) {
			return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
		}
	}
}
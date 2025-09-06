package com.coursefinder.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.coursefinder.entity.Application;
import com.coursefinder.entity.College;
import com.coursefinder.entity.Course;
import com.coursefinder.entity.Student;
import com.coursefinder.enums.ApplicationStatus;
import com.coursefinder.repository.ApplicationRepository;
import com.coursefinder.repository.CollegeRepository;
import com.coursefinder.repository.CourseRepository;
import com.coursefinder.repository.StudentRepository;

@Service
@Transactional
public class ApplicationService {

	@Autowired
	private ApplicationRepository applicationRepository;

	@Autowired
	private StudentRepository studentRepository;

	@Autowired
	private CollegeRepository collegeRepository;

	@Autowired
	private CourseRepository courseRepository;

	@Autowired
	private EmailService emailService;

	public Application submitApplication(Long studentId, Long collegeId, Long courseId, String notes) {
		Student student = studentRepository.findById(studentId)
				.orElseThrow(() -> new RuntimeException("Student not found"));

		College college = collegeRepository.findById(collegeId)
				.orElseThrow(() -> new RuntimeException("College not found"));

		Course course = courseRepository.findById(courseId).orElseThrow(() -> new RuntimeException("Course not found"));

		Application application = new Application(student, college, course);
		application.setNotes(notes);

		Application savedApplication = applicationRepository.save(application);

		// Send email notification
		try {
			emailService.sendApplicationStatusEmail(student.getEmail(), college.getCollegeName(), "submitted");
		} catch (Exception e) {
			// Log error but don't fail the application submission
			System.err.println("Failed to send email: " + e.getMessage());
		}

		return savedApplication;
	}

	public List<Application> getApplicationsByStudent(Long studentId) {
		return applicationRepository.findByStudentId(studentId);
	}

	public List<Application> getApplicationsByCollege(Long collegeId) {
		return applicationRepository.findByCollegeId(collegeId);
	}

	public List<Application> getApplicationsByStatus(ApplicationStatus status) {
		return applicationRepository.findByStatus(status);
	}

	public List<Application> getAllApplications() {
		return applicationRepository.findAll();
	}

	public Application updateApplicationStatus(Long applicationId, ApplicationStatus status) {
		Application application = applicationRepository.findById(applicationId)
				.orElseThrow(() -> new RuntimeException("Application not found"));

		application.setStatus(status);
		Application updatedApplication = applicationRepository.save(application);

		// Send email notification
		try {
			emailService.sendApplicationStatusEmail(application.getStudent().getEmail(),
					application.getCollege().getCollegeName(), status.toString());
		} catch (Exception e) {
			System.err.println("Failed to send email: " + e.getMessage());
		}

		return updatedApplication;
	}
}
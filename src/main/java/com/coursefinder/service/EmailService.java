package com.coursefinder.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

	@Autowired
	private JavaMailSender mailSender;

	public void sendRegistrationEmail(String to, String username) {
		SimpleMailMessage message = new SimpleMailMessage();
		message.setTo(to);
		message.setSubject("Welcome to Course Finder!");
		message.setText(
				"Dear " + username + ",\n\n" + "Thank you for registering with Course Finder and Allocation System.\n"
						+ "You can now search for colleges and courses that match your interests.\n\n"
						+ "Best regards,\n" + "Course Finder Team");

		mailSender.send(message);
	}

	public void sendApplicationStatusEmail(String to, String collegeName, String status) {
		SimpleMailMessage message = new SimpleMailMessage();
		message.setTo(to);
		message.setSubject("Application Status Update");
		message.setText("Dear Student,\n\n" + "Your application to " + collegeName + " has been " + status.toLowerCase()
				+ ".\n" + "Please check your dashboard for more details.\n\n" + "Best regards,\n"
				+ "Course Finder Team");

		mailSender.send(message);
	}

	public void sendNewCourseNotification(String to, String courseName, String collegeName) {
		SimpleMailMessage message = new SimpleMailMessage();
		message.setTo(to);
		message.setSubject("New Course Available!");
		message.setText("Dear Student,\n\n" + "A new course '" + courseName + "' is now available at " + collegeName
				+ ".\n" + "Visit our website to learn more and apply.\n\n" + "Best regards,\n" + "Course Finder Team");

		mailSender.send(message);
	}
}

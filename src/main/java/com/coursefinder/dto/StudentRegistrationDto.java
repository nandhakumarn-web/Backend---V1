package com.coursefinder.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public class StudentRegistrationDto {
	@NotBlank
	@Size(max = 30)
	private String firstName;

	@NotBlank
	@Size(max = 30)
	private String lastName;

	@Email
	@Size(max = 50)
	private String email;

	private LocalDate dateOfBirth;

	@NotBlank
	@Size(max = 30)
	private String username;

	@NotBlank
	@Size(min = 6)
	private String password;

	@Size(max = 30)
	private String qualification;

	@Size(max = 50)
	private String department;

	@Size(max = 30)
	private String course;

	@Size(max = 50)
	private String city;

	@Size(max = 30)
	private String state;

	// Constructors
	public StudentRegistrationDto() {
	}

	// Getters and setters
	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public LocalDate getDateOfBirth() {
		return dateOfBirth;
	}

	public void setDateOfBirth(LocalDate dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getQualification() {
		return qualification;
	}

	public void setQualification(String qualification) {
		this.qualification = qualification;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}
}
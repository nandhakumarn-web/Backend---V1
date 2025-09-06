package com.coursefinder.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "colleges")
public class College {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "college_name", length = 100, nullable = false)
	private String collegeName;

	@Column(length = 200)
	private String address;

	@Column(length = 30)
	private String state;

	@Column(length = 50)
	private String city;

	@Column(name = "establishment_year")
	private LocalDate establishmentYear;

	@Column(length = 50)
	private String email;

	@Column(name = "phone_number", length = 15)
	private String phoneNumber;

	@Column(length = 500)
	private String description;

	@Column(name = "ranking")
	private Integer ranking;

	@Column(name = "total_seats")
	private Integer totalSeats;

	@Column(name = "fees_range")
	private String feesRange;

	@OneToMany(mappedBy = "college", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private Set<Course> courses = new HashSet<>();

	@OneToMany(mappedBy = "college", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private Set<Application> applications = new HashSet<>();

	// Constructors
	public College() {
	}

	public College(String collegeName, String address, String state, String city) {
		this.collegeName = collegeName;
		this.address = address;
		this.state = state;
		this.city = city;
	}

	// Getters and Setters
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCollegeName() {
		return collegeName;
	}

	public void setCollegeName(String collegeName) {
		this.collegeName = collegeName;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public LocalDate getEstablishmentYear() {
		return establishmentYear;
	}

	public void setEstablishmentYear(LocalDate establishmentYear) {
		this.establishmentYear = establishmentYear;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Integer getRanking() {
		return ranking;
	}

	public void setRanking(Integer ranking) {
		this.ranking = ranking;
	}

	public Integer getTotalSeats() {
		return totalSeats;
	}

	public void setTotalSeats(Integer totalSeats) {
		this.totalSeats = totalSeats;
	}

	public String getFeesRange() {
		return feesRange;
	}

	public void setFeesRange(String feesRange) {
		this.feesRange = feesRange;
	}

	public Set<Course> getCourses() {
		return courses;
	}

	public void setCourses(Set<Course> courses) {
		this.courses = courses;
	}

	public Set<Application> getApplications() {
		return applications;
	}

	public void setApplications(Set<Application> applications) {
		this.applications = applications;
	}
}
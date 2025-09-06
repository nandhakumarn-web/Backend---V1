package com.coursefinder.dto;

public class CollegeSearchDto {
	private String state;
	private String city;
	private String collegeName;
	private String courseName;
	private String category;
	private Integer minRanking;
	private Integer maxRanking;
	private String feesRange;
	private int page = 0;
	private int size = 10;

	// Constructors
	public CollegeSearchDto() {
	}

	// Getters and setters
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

	public String getCollegeName() {
		return collegeName;
	}

	public void setCollegeName(String collegeName) {
		this.collegeName = collegeName;
	}

	public String getCourseName() {
		return courseName;
	}

	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public Integer getMinRanking() {
		return minRanking;
	}

	public void setMinRanking(Integer minRanking) {
		this.minRanking = minRanking;
	}

	public Integer getMaxRanking() {
		return maxRanking;
	}

	public void setMaxRanking(Integer maxRanking) {
		this.maxRanking = maxRanking;
	}

	public String getFeesRange() {
		return feesRange;
	}

	public void setFeesRange(String feesRange) {
		this.feesRange = feesRange;
	}

	public int getPage() {
		return page;
	}

	public void setPage(int page) {
		this.page = page;
	}

	public int getSize() {
		return size;
	}

	public void setSize(int size) {
		this.size = size;
	}
}
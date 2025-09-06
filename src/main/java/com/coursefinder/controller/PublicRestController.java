package com.coursefinder.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.coursefinder.dto.ApiResponse;
import com.coursefinder.entity.City;
import com.coursefinder.entity.State;
import com.coursefinder.service.LocationService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/public")
@Tag(name = "Public", description = "Public information endpoints")
@CrossOrigin(origins = "*")
public class PublicRestController {

	@Autowired
	private LocationService locationService;

	@GetMapping("/states")
	@Operation(summary = "Get all states", description = "Get list of all states")
	public ResponseEntity<ApiResponse<List<State>>> getAllStates() {
		try {
			List<State> states = locationService.getAllStates();
			return ResponseEntity.ok(ApiResponse.success("States retrieved successfully", states));
		} catch (Exception e) {
			return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
		}
	}

	@GetMapping("/states/{stateId}/cities")
	@Operation(summary = "Get cities by state", description = "Get all cities in a specific state")
	public ResponseEntity<ApiResponse<List<City>>> getCitiesByState(@PathVariable Long stateId) {
		try {
			List<City> cities = locationService.getCitiesByState(stateId);
			return ResponseEntity.ok(ApiResponse.success("Cities retrieved successfully", cities));
		} catch (Exception e) {
			return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
		}
	}

	@GetMapping("/health")
	@Operation(summary = "Health check", description = "Check if the API is running")
	public ResponseEntity<ApiResponse<String>> healthCheck() {
		return ResponseEntity.ok(ApiResponse.success("API is running", "OK"));
	}
}

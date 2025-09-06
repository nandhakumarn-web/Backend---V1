package com.coursefinder.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.coursefinder.dto.ApiResponse;
import com.coursefinder.dto.AuthenticationRequest;
import com.coursefinder.dto.AuthenticationResponse;
import com.coursefinder.dto.StudentRegistrationDto;
import com.coursefinder.entity.Student;
import com.coursefinder.service.CustomUserDetailsService;
import com.coursefinder.service.StudentService;
import com.coursefinder.util.JwtUtil;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Authentication", description = "Authentication and registration endpoints")
@CrossOrigin(origins = "*")
public class AuthController {

	@Autowired
	private AuthenticationManager authenticationManager;

	@Autowired
	private CustomUserDetailsService userDetailsService;

	@Autowired
	private JwtUtil jwtUtil;

	@Autowired
	private StudentService studentService;

	@PostMapping("/login")
	@Operation(summary = "Student login", description = "Authenticate student and return JWT token")
	public ResponseEntity<ApiResponse<AuthenticationResponse>> login(
			@Valid @RequestBody AuthenticationRequest request) {
		try {
			authenticationManager.authenticate(
					new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));

			UserDetails userDetails = userDetailsService.loadUserByUsername(request.getUsername());
			String token = jwtUtil.generateToken(userDetails);

			Student student = studentService.findByUsername(request.getUsername())
					.orElseThrow(() -> new RuntimeException("Student not found"));

			AuthenticationResponse response = new AuthenticationResponse(token, request.getUsername(), student.getId());

			return ResponseEntity.ok(ApiResponse.success("Login successful", response));

		} catch (BadCredentialsException e) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
					.body(ApiResponse.error("Invalid username or password"));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(ApiResponse.error("Login failed: " + e.getMessage()));
		}
	}

	@PostMapping("/register")
	@Operation(summary = "Student registration", description = "Register a new student")
	public ResponseEntity<ApiResponse<Student>> register(@Valid @RequestBody StudentRegistrationDto registrationDto) {
		try {
			Student student = new Student();
			student.setFirstName(registrationDto.getFirstName());
			student.setLastName(registrationDto.getLastName());
			student.setEmail(registrationDto.getEmail());
			student.setDateOfBirth(registrationDto.getDateOfBirth());
			student.setUsername(registrationDto.getUsername());
			student.setPassword(registrationDto.getPassword());
			student.setQualification(registrationDto.getQualification());
			student.setDepartment(registrationDto.getDepartment());
			student.setCourse(registrationDto.getCourse());
			student.setCity(registrationDto.getCity());
			student.setState(registrationDto.getState());

			Student savedStudent = studentService.registerStudent(student);

			// Remove password from response
			savedStudent.setPassword(null);

			return ResponseEntity.status(HttpStatus.CREATED)
					.body(ApiResponse.success("Registration successful", savedStudent));

		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.error(e.getMessage()));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(ApiResponse.error("Registration failed: " + e.getMessage()));
		}
	}

	@GetMapping("/validate")
	@Operation(summary = "Validate token", description = "Validate JWT token")
	public ResponseEntity<ApiResponse<Boolean>> validateToken(@RequestHeader("Authorization") String token) {
		try {
			if (token.startsWith("Bearer ")) {
				token = token.substring(7);
				String username = jwtUtil.extractUsername(token);
				UserDetails userDetails = userDetailsService.loadUserByUsername(username);

				boolean isValid = jwtUtil.validateToken(token, userDetails);
				return ResponseEntity.ok(ApiResponse.success("Token validation result", isValid));
			}
			return ResponseEntity.badRequest().body(ApiResponse.error("Invalid token format"));
		} catch (Exception e) {
			return ResponseEntity.badRequest().body(ApiResponse.error("Token validation failed"));
		}
	}
}
package com.coursefinder.service;

import com.coursefinder.entity.Student;
import com.coursefinder.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class StudentService {

	@Autowired
	private StudentRepository studentRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	public Student registerStudent(Student student) {
		// Check if username or email already exists
		if (studentRepository.existsByUsername(student.getUsername())) {
			throw new RuntimeException("Username already exists");
		}
		if (studentRepository.existsByEmail(student.getEmail())) {
			throw new RuntimeException("Email already exists");
		}

		// Encode password
		student.setPassword(passwordEncoder.encode(student.getPassword()));

		return studentRepository.save(student);
	}

	public Optional<Student> findByUsername(String username) {
		return studentRepository.findByUsername(username);
	}

	public Optional<Student> findByEmail(String email) {
		return studentRepository.findByEmail(email);
	}

	public Student updateStudent(Student student) {
		return studentRepository.save(student);
	}

	public void deleteStudent(Long id) {
		studentRepository.deleteById(id);
	}

	public List<Student> getAllStudents() {
		return studentRepository.findAll();
	}

	public Optional<Student> getStudentById(Long id) {
		return studentRepository.findById(id);
	}

	public boolean isUsernameAvailable(String username) {
		return !studentRepository.existsByUsername(username);
	}

	public boolean isEmailAvailable(String email) {
		return !studentRepository.existsByEmail(email);
	}
}

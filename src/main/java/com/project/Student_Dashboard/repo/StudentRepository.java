package com.project.Student_Dashboard.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.Student_Dashboard.model.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {
	
	Student findByEmail(String email);
}
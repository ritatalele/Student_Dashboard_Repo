package com.project.Student_Dashboard.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.Student_Dashboard.auth.entity.AuthUser;
import com.project.Student_Dashboard.model.StudentQuestion;

public interface StudentQuestionRepository extends JpaRepository<StudentQuestion, Long> {

	// Faculty dashboard
	List<StudentQuestion> findByFacultyRegNoOrderByAskedAtDesc(String facultyRegNo);

	// Student dashboard
	List<StudentQuestion> findByStudentRegNoOrderByAskedAtDesc(String studentRegNo);

	long countByFacultyRegNoAndStatus(String facultyRegNo, String status);
	
	void deleteByStudentRegNo(String studentRegNo);
}


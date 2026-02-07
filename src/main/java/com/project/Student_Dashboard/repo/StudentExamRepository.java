package com.project.Student_Dashboard.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.Student_Dashboard.model.StudentExam;

public interface StudentExamRepository extends JpaRepository<StudentExam, Long> { }

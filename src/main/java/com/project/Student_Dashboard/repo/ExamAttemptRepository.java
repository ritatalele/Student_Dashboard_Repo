package com.project.Student_Dashboard.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.Student_Dashboard.auth.entity.AuthUser;
import com.project.Student_Dashboard.model.Exam;
import com.project.Student_Dashboard.model.ExamAttempt;

public interface ExamAttemptRepository
extends JpaRepository<ExamAttempt, Long> {

List<ExamAttempt> findByStudent(AuthUser student);

boolean existsByStudentAndExam(AuthUser student, Exam exam);

void deleteByStudent(AuthUser student);
}


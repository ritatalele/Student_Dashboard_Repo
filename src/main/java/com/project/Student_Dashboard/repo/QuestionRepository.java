package com.project.Student_Dashboard.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.Student_Dashboard.auth.entity.AuthUser;
import com.project.Student_Dashboard.model.Exam;
import com.project.Student_Dashboard.model.Question;

public interface QuestionRepository extends JpaRepository<Question, Long> {
	//List<Question> findByExam_ExamId(Long examId); 
	
	List<Question> findByExam(Exam exam);
	
}

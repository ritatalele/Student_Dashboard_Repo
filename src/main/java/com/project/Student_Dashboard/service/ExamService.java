package com.project.Student_Dashboard.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.Student_Dashboard.auth.entity.AuthUser;
import com.project.Student_Dashboard.auth.repo.AuthUserRepository;
import com.project.Student_Dashboard.model.Exam;
import com.project.Student_Dashboard.model.Marks;
import com.project.Student_Dashboard.model.Question;
import com.project.Student_Dashboard.model.StudentExam;
import com.project.Student_Dashboard.model.User;
import com.project.Student_Dashboard.repo.ExamRepository;
import com.project.Student_Dashboard.repo.MarksRepository;
import com.project.Student_Dashboard.repo.QuestionRepository;
import com.project.Student_Dashboard.repo.StudentExamRepository;

@Service //cmeans this class contains the business logic of the application
public class ExamService {

    @Autowired
    private ExamRepository examRepo;

    @Autowired
    private MarksRepository marksRepo;

    @Autowired
    private QuestionRepository questionRepo;

    @Autowired
    private StudentExamRepository studentExamRepo;
    
    @Autowired
    private AuthUserRepository authUserRepo;


    public List<Exam> getAllExams() {
        return examRepo.findAll();
    }

    public void deleteExam(int id) {
    	examRepo.deleteById((long) id);
    }
    public void saveExam(Exam exam) {
    	examRepo.save(exam);
    }

    public Exam getExamById(Long id) {
        return examRepo.findById(id).orElse(null);
    }

    public List<Exam> getActiveExams() {
        return examRepo.findByActiveTrue();
    }

    public List<Question> getQuestionsByExamId(Long examId) {

        Exam exam = examRepo.findById(examId).orElseThrow();
        return questionRepo.findByExam(exam);
    }


    //this method is called when student clicks Submit Exam
    public void evaluateExam(Long examId,
            String registrationNumber,
            Map<String, String> answers) {

    	Exam exam = examRepo.findById(examId).orElseThrow();

    	List<Question> questions = questionRepo.findByExam(exam);

    	int score = 0;
    	for (Question q : questions) {
    		String selected = answers.get("q_" + q.getQuestionId());
    		if (selected != null &&
    				selected.equalsIgnoreCase(q.getCorrectOption())) {
    			score += 1; 
    		}
    	}

    	AuthUser student = authUserRepo
    			.findByRegistrationNumber(registrationNumber)
    			.orElseThrow(() -> new RuntimeException("Student not found"));

    	Marks marks = new Marks();
    	marks.setStudent(student);
    	marks.setSubject(exam.getSubject());
    	marks.setMarksObtained(score);
    	marks.setMaxMarks(exam.getTotalMarks());
    	marks.setExamDate(LocalDate.now());
    	marks.setPublished(false); // faculty must publish

    	marksRepo.save(marks);
    }
}
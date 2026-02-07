package com.project.Student_Dashboard.controller;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.project.Student_Dashboard.auth.entity.AuthUser;
import com.project.Student_Dashboard.auth.repo.AuthUserRepository;
import com.project.Student_Dashboard.model.Exam;
import com.project.Student_Dashboard.model.Question;
import com.project.Student_Dashboard.model.StudentQuestion;
import com.project.Student_Dashboard.repo.ExamRepository;
import com.project.Student_Dashboard.repo.QuestionRepository;
import com.project.Student_Dashboard.repo.StudentQuestionRepository;

@Controller
@RequestMapping("/faculty/questions")
public class FacultyQuestionController {

    @Autowired
    private ExamRepository examRepo;

    @Autowired
    private QuestionRepository questionRepo;

    @Autowired
    private AuthUserRepository authUserRepo;

    @Autowired
    private StudentQuestionRepository studentquestionRepo;
    
    @GetMapping("/add/{examId}")
    public String addQuestionForm(@PathVariable Long examId, Model model) {

        Exam exam = examRepo.findById(examId).orElseThrow();

        Question question = new Question();
        question.setExam(exam);

        model.addAttribute("question", question);
        model.addAttribute("exam", exam);

        return "faculty-add-question";
    }

    @PostMapping("/save")
    public String saveQuestion(@ModelAttribute Question question) {

        questionRepo.save(question);

        return "redirect:/faculty/questions/add/" + question.getExam().getExamId();
    }
    @GetMapping
    public String facultyQuestions(Model model, Authentication auth) {

        AuthUser faculty = authUserRepo.findByEmail(auth.getName()).orElseThrow();

        model.addAttribute("questions", studentquestionRepo.findByFacultyRegNoOrderByAskedAtDesc(
                        faculty.getRegistrationNumber()));

        model.addAttribute("pendingCount",studentquestionRepo.countByFacultyRegNoAndStatus(
                        faculty.getRegistrationNumber(), "PENDING"));

        return "faculty-questions";
    }

    @PostMapping("/answer")
    public String submitAnswer(@RequestParam Long questionId,
            				   @RequestParam String answer) {

        StudentQuestion q = studentquestionRepo.findById(questionId).orElseThrow();
        q.setAnswer(answer);
        q.setAnsweredAt(LocalDateTime.now());
        q.setStatus("ANSWERED");

        studentquestionRepo.save(q);
        return "redirect:/faculty/questions";
    }
}


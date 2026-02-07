package com.project.Student_Dashboard.controller;

import java.time.LocalDateTime;

import org.springframework.security.core.Authentication;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.project.Student_Dashboard.auth.entity.AuthUser;
import com.project.Student_Dashboard.auth.repo.AuthUserRepository;
import com.project.Student_Dashboard.model.StudentQuestion;
import com.project.Student_Dashboard.repo.StudentQuestionRepository;
import com.project.Student_Dashboard.repo.UserRepository;

@Controller
@RequestMapping("/student/question")
public class StudentQuestionController {

    @Autowired
    private AuthUserRepository authUserRepo;

    @Autowired
    private StudentQuestionRepository questionRepo;

    @GetMapping("/ask")
    public String askQuestionPage(Model model) {
    	model.addAttribute("faculties", authUserRepo.findByRole("FACULTY"));

        return "student-ask-question";
    }

    @PostMapping("/ask")
    public String submitQuestion(
            @RequestParam String facultyRegNo,
            @RequestParam String question,
            Authentication auth) {

        AuthUser student = authUserRepo .findByEmail(auth.getName()).orElseThrow();

        StudentQuestion q = new StudentQuestion();
        q.setStudentRegNo(student.getRegistrationNumber());
        q.setFacultyRegNo(facultyRegNo);
        q.setQuestion(question);
        q.setAskedAt(LocalDateTime.now());
        q.setStatus("PENDING");

        questionRepo.save(q);

        return "redirect:/student/question/history";
    }
    @GetMapping("/history")
    public String studentQuestions(Model model, Authentication auth) {
        AuthUser student = authUserRepo.findByEmail(auth.getName()).orElseThrow();

        model.addAttribute("questions", questionRepo.findByStudentRegNoOrderByAskedAtDesc(
                student.getRegistrationNumber()));

        return "student-question-history";
    }

}

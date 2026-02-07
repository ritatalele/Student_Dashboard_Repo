package com.project.Student_Dashboard.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.project.Student_Dashboard.auth.entity.AuthUser;
import com.project.Student_Dashboard.auth.repo.AuthUserRepository;
import com.project.Student_Dashboard.service.MarksService;

@Controller
@RequestMapping("/student/marks")
public class MarksController {

    @Autowired
    private MarksService marksService;

    @Autowired
    private AuthUserRepository authUserRepo;

    //STUDENT VIEW MARKS
    @GetMapping
    public String viewMarks(Model model, Authentication auth) {

        String email = auth.getName();

        AuthUser student = authUserRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        model.addAttribute("marks",marksService.getPublishedMarks(student));

        model.addAttribute("studentName", student.getName());

        return "student-marks";
    }
}

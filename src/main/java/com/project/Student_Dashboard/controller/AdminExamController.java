package com.project.Student_Dashboard.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.project.Student_Dashboard.model.Exam;
import com.project.Student_Dashboard.service.ExamService;

@Controller
@RequestMapping("/admin/exams")
public class AdminExamController {

    @Autowired
    private ExamService examService;

    @GetMapping("/enable/{id}")
    public String enableExam(@PathVariable Long id) {

        Exam exam = examService.getExamById(id);

        if (exam != null) {
            exam.setActive(true);
            examService.saveExam(exam);
        }

        return "redirect:/admin/exams";
    }
}

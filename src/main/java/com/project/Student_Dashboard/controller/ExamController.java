package com.project.Student_Dashboard.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.security.core.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.project.Student_Dashboard.auth.entity.AuthUser;
import com.project.Student_Dashboard.auth.repo.AuthUserRepository;
import com.project.Student_Dashboard.model.Exam;
import com.project.Student_Dashboard.model.ExamAttempt;
import com.project.Student_Dashboard.model.Marks;
import com.project.Student_Dashboard.model.Question;
import com.project.Student_Dashboard.model.User;
import com.project.Student_Dashboard.repo.ExamAttemptRepository;
import com.project.Student_Dashboard.repo.ExamRepository;
import com.project.Student_Dashboard.repo.MarksRepository;
import com.project.Student_Dashboard.repo.QuestionRepository;
import com.project.Student_Dashboard.service.ExamService;
import org.springframework.ui.Model;

@Controller
@RequestMapping("/student")
public class ExamController {

    @Autowired
    private ExamService examService;
    
    @Autowired
    private ExamRepository examRepo;
    
    @Autowired
    private MarksRepository marksRepo;

    @Autowired
    private QuestionRepository questionRepo;
    
    @Autowired
    private AuthUserRepository authUserRepo;

    @Autowired
    private ExamAttemptRepository examAttemptRepo;
    
    @GetMapping
    public String viewExams(Model model) {
        model.addAttribute("exams", examService.getAllExams());
        return "exams";
    }

    @GetMapping("/start/{examId}")
    public String startExam(@PathVariable Long examId, Model model) {

        Exam exam = examRepo.findById(examId).orElseThrow();

        model.addAttribute("exam", exam);
        model.addAttribute("questions", questionRepo.findByExam(exam));
        
        model.addAttribute("durationSeconds", exam.getDuration() * 60);

        return "student-exam";
    }

    @PostMapping("/submit")
    public String submitExam(
            @RequestParam Long examId,
            @RequestParam Map<String, String> answers,
            Authentication authentication) {

        AuthUser student = authUserRepo
                .findByEmail(authentication.getName())
                .orElseThrow();

        Exam exam = examRepo.findById(examId).orElseThrow();

        List<Question> questions = questionRepo.findByExam(exam);

        int score = 0;
        for (Question q : questions) {
            String selected = answers.get("q_" + q.getQuestionId());
            if (selected != null &&
                selected.equalsIgnoreCase(q.getCorrectOption())) {
                score++;
            }
        }

        //Save marks
        Marks marks = new Marks();
        marks.setStudent(student);
        marks.setSubject(exam.getSubject());
        marks.setMarksObtained(score);
        marks.setMaxMarks(questions.size());
        marks.setExamDate(LocalDate.now());
        marks.setPublished(false);
        marksRepo.save(marks);

        if (!examAttemptRepo.existsByStudentAndExam(student, exam)) {
            ExamAttempt attempt = new ExamAttempt();
            attempt.setStudent(student);
            attempt.setExam(exam);
            attempt.setSubmitted(true);
            attempt.setAttemptedAt(LocalDate.now().atStartOfDay());
            examAttemptRepo.save(attempt);
        }

        return "redirect:/student/exams";
    }

 // ===== ADMIN CREATE EXAM =====
    @GetMapping("/admin/addExam")
    public String addExamForm(Model model) {

        model.addAttribute("exam", new Exam());

        return "add-exam";
    }

    @PostMapping("/admin/saveExam")
    public String saveExam(@ModelAttribute Exam exam) {

        examService.saveExam(exam);

        return "redirect:/admin/dashboard";
    }
    @GetMapping("/exams")
    public String studentExams(Model model, Authentication auth) {

        AuthUser student = authUserRepo
                .findByEmail(auth.getName())
                .orElseThrow();

        //Direct DB queries
        List<Exam> availableExams =
                examRepo.findAvailableExams(student);

        List<Exam> attemptedExams =
                examRepo.findAttemptedExams(student);

        model.addAttribute("availableExams", availableExams);
        model.addAttribute("givenExams", attemptedExams);

        return "student-exams";
    }
}

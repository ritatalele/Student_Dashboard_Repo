package com.project.Student_Dashboard.controller;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.project.Student_Dashboard.auth.entity.AuthUser;
import com.project.Student_Dashboard.auth.repo.AuthUserRepository;
import com.project.Student_Dashboard.model.CalendarEvent;
import com.project.Student_Dashboard.model.Exam;
import com.project.Student_Dashboard.model.Marks;
import com.project.Student_Dashboard.model.Notification;
import com.project.Student_Dashboard.model.Question;
import com.project.Student_Dashboard.repo.CalendarEventRepository;
import com.project.Student_Dashboard.repo.ExamRepository;
import com.project.Student_Dashboard.repo.NotificationRepository;
import com.project.Student_Dashboard.repo.QuestionRepository;

@Controller
@RequestMapping("/faculty")
public class FacultyDashboardController {

    @Autowired
    private ExamRepository examRepo;

    @Autowired
    private AuthUserRepository authUserRepo;
    
    @Autowired
    private QuestionRepository questionRepo;
    
    @Autowired
    private CalendarEventRepository calendarEventRepo;

    @Autowired
    private NotificationRepository notificationRepo;

    @GetMapping("/dashboard")
    public String facultyDashboard(Model model, Authentication authentication) {

        String email = authentication.getName();

        AuthUser faculty = authUserRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Faculty not found"));

     //Total exams created by this faculty
        long totalExams = examRepo.countByCreatedBy(faculty);

        //Total students
        long totalStudents = authUserRepo.countByRole("STUDENT");

        model.addAttribute("facultyName", faculty.getName());
        model.addAttribute("totalExams", totalExams);
        model.addAttribute("totalStudents", totalStudents);

        model.addAttribute("exams",examRepo.findByCreatedBy(faculty));

        model.addAttribute("examCount",examRepo.countByCreatedBy(faculty));
        
        YearMonth month = YearMonth.now();
        LocalDate start = month.atDay(1);
        LocalDate end = month.atEndOfMonth();

        List<CalendarEvent> events = calendarEventRepo.findByEventDateBetween(start, end);

        Map<Integer, List<CalendarEvent>> calendarEventMap = new HashMap<>();

        for (CalendarEvent e : events) {
            int day = e.getEventDate().getDayOfMonth();
            calendarEventMap
                .computeIfAbsent(day, k -> new ArrayList<>())
                .add(e);
        }
        LocalDate today = LocalDate.now();
        model.addAttribute("todayDay", today.getDayOfMonth());


        model.addAttribute("calendarEventMap", calendarEventMap);
        model.addAttribute("currentMonth", month.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH));
        model.addAttribute("currentYear", month.getYear());
        model.addAttribute("daysInMonth", month.lengthOfMonth());

        return "faculty-dashboard";
    }

    @GetMapping("/students")
    public String viewStudents(Model model) {

        List<AuthUser> students = authUserRepo.findByRole("STUDENT");

        model.addAttribute("students", students);

        return "faculty-manage-students";
    }

    @GetMapping("/create-exam")
    public String createExam(Model model) {
        model.addAttribute("exam", new Exam());
        return "faculty-create-exam";
    }
    
    @PostMapping("/save")
    public String saveQuestion(@ModelAttribute Question question) {

        questionRepo.save(question);
         return "redirect:/faculty/dashboard";
    }
    
}

package com.project.Student_Dashboard.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.project.Student_Dashboard.auth.entity.AuthUser;
import com.project.Student_Dashboard.auth.repo.AuthUserRepository;
import com.project.Student_Dashboard.model.*;
import com.project.Student_Dashboard.repo.CalendarEventRepository;
import com.project.Student_Dashboard.repo.ExamAttemptRepository;
import com.project.Student_Dashboard.repo.ExamRepository;
import com.project.Student_Dashboard.repo.LoginHistoryRepo;
import com.project.Student_Dashboard.repo.MarksRepository;
import com.project.Student_Dashboard.repo.NotificationRepository;
import com.project.Student_Dashboard.repo.StudentQuestionRepository;
import com.project.Student_Dashboard.repo.UserRepository;
import com.project.Student_Dashboard.service.*;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/admin")
public class AdminDashboardController {

    @Autowired
    private NoticeService noticeService;

    @Autowired
    private MarksService marksService;

    @Autowired
    private ExamService examService;

    @Autowired
    private UserRepository userRepo;
    
    @Autowired
    private AuthUserRepository authUserRepo;
    
    @Autowired
    LoginHistoryRepo historyRepo;

    @Autowired
    private CalendarEventRepository calendarRepo;
    
    @Autowired
    private NotificationRepository notificationRepo;
    
    @Autowired
    private ExamRepository examRepo;
    
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;
    
    @Autowired
    private MarksRepository marksRepo;
    
    @Autowired
    private ExamAttemptRepository examattemptRepo;
    
    @Autowired
    private StudentQuestionRepository studentquestionRepo;

    @GetMapping("/dashboard")
    public String adminDashboard(Model model, Authentication auth, HttpSession session) {
    	//logged-in username/email
    	String email = auth.getName();

    	 //fetch admin from auth_users table
        AuthUser admin = authUserRepo.findByEmail(email)
                .orElseThrow(() ->
                    new RuntimeException("Admin not found in auth_users table"));

        // send admin name to UI
        model.addAttribute("adminName", admin.getName());
        
        model.addAttribute("notices", noticeService.getLatestNotices());

        model.addAttribute("examsCount", examService.getAllExams().size());

        model.addAttribute("studentsCount", authUserRepo.countByRoleIgnoreCase("STUDENT"));

        model.addAttribute("facultyCount", authUserRepo.countByRoleIgnoreCase("FACULTY"));

        model.addAttribute("resultsCount",marksService.getAllMarks().size());
        
     // Convert to JSON-safe structure
        List<CalendarEvent> events = calendarRepo.findAll();

        List<Map<String, String>> calendarEvents =
            events.stream().map(e -> {
                Map<String, String> map = new HashMap<>();
                map.put("date", e.getEventDate().toString());   
                map.put("title", e.getTitle());
                map.put("type", e.getType());   
                return map;
            }).collect(Collectors.toList());

        model.addAttribute("calendarEvents", calendarEvents);
        
        long maleCount = authUserRepo.countByRoleIgnoreCaseAndGenderIgnoreCase("STUDENT", "MALE");

        long femaleCount = authUserRepo.countByRoleIgnoreCaseAndGenderIgnoreCase("STUDENT", "FEMALE");

        model.addAttribute("male", maleCount);
        model.addAttribute("female", femaleCount);


        model.addAttribute("notifications",notificationRepo.findTop5ByReceiverRoleOrderByCreatedAtDesc("ADMIN"));

        model.addAttribute("notificationCount",notificationRepo.countByReceiverRoleAndIsReadFalse("ADMIN"));

        return "admin-dashboard";
    }
    
    @PostMapping("/admin/notification/read/{id}")
    @ResponseBody
    public void markNotificationRead(@PathVariable Long id) {

        Notification n = notificationRepo.findById(id).orElse(null);

        if (n != null) {
            n.setRead(true);
            notificationRepo.save(n);
        }
    }
    
    // =============== STUDENT MANAGEMENT ===============

 // SHOW FORM
    @GetMapping("/calendar/add")
    public String addEventForm(Model model) {
        model.addAttribute("event", new CalendarEvent());
        return "add-calendar-event";
    }

    // SAVE EVENT
    @PostMapping("/calendar/save")
    public String saveEvent(@ModelAttribute CalendarEvent event) {
        calendarRepo.save(event);
        return "redirect:/admin/dashboard";
    }

    @GetMapping("/students")
    public String viewStudents(Model model) {

        List<AuthUser> students = authUserRepo.findByRole("STUDENT");

        model.addAttribute("students", students);

        return "manage-students";
    }
    @GetMapping("/student/delete/{regNo}")
    public String deleteStudent(@PathVariable String regNo) {

        AuthUser student = authUserRepo
                .findByRegistrationNumber(regNo)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        marksRepo.deleteByStudent(student);
        examattemptRepo.deleteByStudent(student);
        studentquestionRepo.deleteByStudentRegNo(regNo);

        authUserRepo.delete(student);

        return "redirect:/admin/students";
    }

    // =============== NOTICE MANAGEMENT ===============

    @GetMapping("/notice/delete/{id}")
    public String deleteNotice(@PathVariable Long id) {

        noticeService.deleteNotice(id);

        return "redirect:/admin/dashboard";
    }

    // =============== EXAM MANAGEMENT ===============

    @GetMapping("/exam/delete/{id}")
    public String deleteExam(@PathVariable int id) {

        examService.deleteExam(id);

        return "redirect:/admin/dashboard";
    }
    @GetMapping("/faculty")
    public String viewFaculty(Model model) {

        List<AuthUser> faculty =
                authUserRepo.findByRole("FACULTY");

        model.addAttribute("faculty", faculty);

        return "manage-faculty";
    }

 // =============== EXAM MANAGEMENT ===============

    @GetMapping("/exams")
    public String viewExams(Model model) {

        model.addAttribute("exams",
            examService.getAllExams());

        return "manage-exams";
    }
    @GetMapping("/approve-exam/{id}")
    public String approveExam(@PathVariable Long id) {

        Exam exam = examRepo.findById(id).orElseThrow();
        exam.setActive(true);

        examRepo.save(exam);
        return "redirect:/admin/exams";
    }
 // =============== NOTICE MANAGEMENT PAGE ===============

    

    @GetMapping("/notices")
    public String viewNotices(Model model) {

        model.addAttribute("notices",
            noticeService.getAllNotices());

        return "manage-notices";
    }
 // ========== SHOW ADD NOTICE FORM ==========
    @GetMapping("/notice/add")
    public String addNoticeForm(Model model) {

        model.addAttribute("notice", new Notice());

        return "add-notice";
    }


    // ========== SAVE NOTICE ==========
    @PostMapping("/notice/save")
    public String saveNotice(@ModelAttribute Notice notice,
                             Authentication auth) {

        notice.setCreatedBy(auth.getName());
        notice.setCreatedAt(java.time.LocalDateTime.now());

        noticeService.saveNotice(notice);

        return "redirect:/admin/notices";
    }


    // ========== EDIT NOTICE FORM ==========
    @GetMapping("/notice/edit/{id}")
    public String editNotice(@PathVariable Long id, Model model) {

        model.addAttribute("notice",
            noticeService.getNoticeById(id));

        return "add-notice";   // reuse same page
    }


    // ========== SEARCH NOTICE ==========
    @GetMapping("/notices/search")
    public String searchNotice(@RequestParam String keyword,
                               Model model) {

        model.addAttribute("notices",
            noticeService.searchByTitle(keyword));

        return "manage-notices";
    }


    // ========== FILTER BY DATE ==========
    @GetMapping("/notices/date")
    public String filterByDate(@RequestParam String date,
                               Model model) {

        model.addAttribute("notices",
            noticeService.findByDate(date));

        return "manage-notices";
    }

 // =============== REPORTS PAGE ===============

    @GetMapping("/reports")
    public String viewReports(Model model) {

        // Total counts
        long students = userRepo.findAll()
            .stream()
            .filter(u -> u.getRole().toString().equalsIgnoreCase("student"))
            .count();

        long faculty = userRepo.findAll()
            .stream()
            .filter(u -> u.getRole().toString().equalsIgnoreCase("faculty"))
            .count();

        long exams = examService.getAllExams().size();
        long results = marksService.getAllMarks().size();
        long notices = noticeService.getAllNotices().size();

        model.addAttribute("studentsCount", students);
        model.addAttribute("facultyCount", faculty);
        model.addAttribute("examsCount", exams);
        model.addAttribute("resultsCount", results);
        model.addAttribute("noticesCount", notices);

        // List data
        model.addAttribute("allStudents",
            userRepo.findAll()
                .stream()
                .filter(u -> u.getRole().toString().equalsIgnoreCase("student"))
                .toList());

        model.addAttribute("allFaculty",
            userRepo.findAll()
                .stream()
                .filter(u -> u.getRole().toString().equalsIgnoreCase("faculty"))
                .toList());

        model.addAttribute("allExams",
            examService.getAllExams());

        return "manage-reports";
    }
    
 // ========== STUDENT WISE RESULT REPORT ==========

    @GetMapping("/report/student/{regNo}")
    public String studentReport(@PathVariable("regNo") String regNo, Model model) {

        //fetch student correctly
        AuthUser student = authUserRepo
                .findByRegistrationNumber(regNo)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        //fetch marks of THIS student only
        List<Marks> marks = marksService.getAllMarks()
                .stream()
                .filter(m -> m.getStudent().equals(student))
                .toList();

        int total = marks.stream()
                .mapToInt(Marks::getMarksObtained)
                .sum();

        int max = marks.stream()
                .mapToInt(Marks::getMaxMarks)
                .sum();

        double percentage = max == 0 ? 0 : (total * 100.0 / max);

        model.addAttribute("student", student);
        model.addAttribute("marks", marks);
        model.addAttribute("total", total);
        model.addAttribute("max", max);
        model.addAttribute("percentage", percentage);

        return "student-report";
    }
    @GetMapping("/faculty/add")
    public String addFacultyForm(Model model) {
        model.addAttribute("faculty", new AuthUser());
        return "add-faculty";
    }
    private String generateFacultyRegNo() {
        long count = authUserRepo.countByRoleIgnoreCase("FACULTY") + 1;
        return "FAC2026" + String.format("%05d", count);
    }

    @PostMapping("/faculty/save")
    public String saveFaculty(@ModelAttribute AuthUser faculty) {

        faculty.setRegistrationNumber(generateFacultyRegNo());
        faculty.setRole("FACULTY");
        faculty.setPassword(passwordEncoder.encode(faculty.getPassword()));

        authUserRepo.save(faculty);

        return "redirect:/admin/faculty";
    }

    @GetMapping("/recent-students")
    public String recentStudents(Model model) {

        model.addAttribute(
                "students",
                authUserRepo
                    .findTop5ByRoleOrderByRegistrationNumberDesc("STUDENT")
        );

        return "recent-students";
    }





}

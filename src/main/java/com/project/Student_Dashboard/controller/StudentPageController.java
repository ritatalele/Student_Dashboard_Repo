package com.project.Student_Dashboard.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List; //to store multiple objects
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired; //enables dependency injection
import org.springframework.security.core.Authentication; //hold info about the currently logged in user
import org.springframework.stereotype.Controller; //Marks this class as Spring MVC Controller
import org.springframework.web.bind.annotation.GetMapping; //to map http get request to methods
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.project.Student_Dashboard.auth.entity.AuthUser;
import com.project.Student_Dashboard.auth.repo.AuthUserRepository;
import com.project.Student_Dashboard.model.CalendarEvent;
import com.project.Student_Dashboard.model.Exam;
import com.project.Student_Dashboard.model.Notice;
import com.project.Student_Dashboard.model.NoticeRead;
import com.project.Student_Dashboard.model.Question;

//Repositories used to talk to the database
import com.project.Student_Dashboard.repo.AttendanceRepository;
import com.project.Student_Dashboard.repo.CalendarEventRepository;
import com.project.Student_Dashboard.repo.ExamRepository;
import com.project.Student_Dashboard.repo.MarksRepository;
import com.project.Student_Dashboard.repo.NoticeReadRepository;
import com.project.Student_Dashboard.repo.NoticeRepository;
import com.project.Student_Dashboard.repo.QuestionRepository;
//service layer for marks-related business logic
import com.project.Student_Dashboard.service.MarksService;

import org.springframework.ui.Model;;

@Controller
public class StudentPageController {

	@Autowired
	private AuthUserRepository authUserRepo;

	@Autowired
	private NoticeRepository noticeRepository;

	@Autowired
	private NoticeReadRepository noticeReadRepository;

	@Autowired
	private AttendanceRepository attendanceRepository;

	@Autowired
	private MarksService markService;

	@Autowired
	private CalendarEventRepository calendarRepo;

	@Autowired
	private ExamRepository examRepo;

	@Autowired
	private QuestionRepository questionRepo;

	@Autowired
	private MarksRepository marksRepo;

	@GetMapping("/student/dashboard")
	public String dashboard(Model model, Authentication authentication) {

		//Logged-in email
		String email = authentication.getName();

		//Fetch student from auth_user
		AuthUser student = authUserRepo.findByEmail(email).orElseThrow(() -> new RuntimeException("Student not found"));

		String studentId = student.getRegistrationNumber();

		long totalDays = attendanceRepository.countByStudentId(studentId);
		long presentDays = attendanceRepository.countByStudentIdAndStatus(studentId, "P");

		int attendancePercentage = totalDays == 0 ? 0 : (int) ((presentDays * 100) / totalDays);

		String attendanceStatus = attendancePercentage < 75 ? "DEFAULTER" : "SAFE";

		List<Notice> notices = noticeRepository.findTop5ByOrderByCreatedAtDesc();

		Map<Long, Boolean> unreadMap = new HashMap<>();

		for (Notice notice : notices) {
			boolean isRead = noticeReadRepository.existsByUserAndNotice(student, notice);
			unreadMap.put(notice.getNoticeId(), !isRead);
		}

		model.addAttribute("studentName", student.getName());
		model.addAttribute("attendancePercentage", attendancePercentage);
		model.addAttribute("presentDays", presentDays);
		model.addAttribute("totalDays", totalDays);
		model.addAttribute("attendanceStatus", attendanceStatus);
		model.addAttribute("notices", notices);
		model.addAttribute("unreadMap", unreadMap);
		model.addAttribute("activePage", "dashboard");

		model.addAttribute("examList", examRepo.findByActiveTrue());

		List<CalendarEvent> events = calendarRepo.findAll();
		if (events == null) {
			events = List.of();
		}

		Map<Integer, List<CalendarEvent>> calendarEventMap = new HashMap<>();

		for (CalendarEvent e : events) {
			int day = e.getEventDate().getDayOfMonth();
			calendarEventMap.computeIfAbsent(day, k -> new ArrayList<>()).add(e);
		}

		model.addAttribute("calendarEventMap", calendarEventMap);

		return "student-dashboard";
	}


	@PostMapping("/student/notice/read/{noticeId}")
	@ResponseBody
	public void markNoticeAsRead(@PathVariable Long noticeId, Authentication authentication) {

		String email = authentication.getName();

		AuthUser student = authUserRepo.findByEmail(email).orElseThrow(() -> new RuntimeException("Student not found"));

		Notice notice = noticeRepository.findById(noticeId).orElse(null);

		if (notice == null)
			return;

		boolean alreadyRead = noticeReadRepository.existsByUserAndNotice(student, notice);

		if (!alreadyRead) {
			NoticeRead read = new NoticeRead(student, notice);
			noticeReadRepository.save(read);
		}
	}

	//Start exam
	@GetMapping("/student/take/{examId}")
	public String takeExam(@PathVariable Long examId, Model model) {

		Exam exam = examRepo.findById(examId).orElseThrow(() -> new RuntimeException("Exam not found"));

		if (!exam.isActive()) {
			throw new RuntimeException("Exam is not active");
		}

		List<Question> questions = questionRepo.findByExam(exam);

		if (questions.isEmpty()) {
			throw new RuntimeException("No questions added yet");
		}

		model.addAttribute("exam", exam);
		model.addAttribute("questions", questions);

		return "student-take-exam";
	}
}

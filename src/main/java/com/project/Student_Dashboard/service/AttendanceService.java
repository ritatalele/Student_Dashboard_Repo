package com.project.Student_Dashboard.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.project.Student_Dashboard.repo.AttendanceRepository;

@Service
public class AttendanceService {

    @Autowired
    private AttendanceRepository attendanceRepo;

    public long getTotalClasses(String studentId) {
        return attendanceRepo.countByStudentId(studentId);
    }

    public long getPresentDays(String studentId) {
        return attendanceRepo.countByStudentIdAndStatus(studentId, "Present");
    }

    public int getAttendancePercentage(String studentId) {

        long total = getTotalClasses(studentId);
        if (total == 0) return 0;

        long present = getPresentDays(studentId);
        return (int) ((present * 100) / total);
    }

    public String getAttendanceStatus(int percentage) {
        return percentage >= 75 ? "SAFE" : "DEFAULTER";
    }
}

package com.project.Student_Dashboard.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.Student_Dashboard.model.Attendance;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

    List<Attendance> findByStudentId(Long studentId);

    long countByStudentId(String studentId);

    long countByStudentIdAndStatus(String studentId, String status);
}


package com.project.Student_Dashboard.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.Student_Dashboard.model.TimeTable;

public interface TimetableRepository extends JpaRepository<TimeTable, Long> { List<TimeTable> findByClassSection(String classSection); }

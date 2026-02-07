package com.project.Student_Dashboard.repo;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.Student_Dashboard.model.CalendarEvent;

public interface CalendarEventRepository
        extends JpaRepository<CalendarEvent, Integer> {

    // Find events for a specific date
	List<CalendarEvent> findByEventDateBetween(LocalDate startDate, LocalDate endDate);
}

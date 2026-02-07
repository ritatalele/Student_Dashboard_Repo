package com.project.Student_Dashboard.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.Student_Dashboard.model.TimeTable;
import com.project.Student_Dashboard.repo.TimetableRepository;

@Service
public class TimetableService {

    @Autowired
    private TimetableRepository timetableRepo;

    public List<TimeTable> getTimetableForClass(String classSection) {
        return timetableRepo.findByClassSection(classSection);
    }

    public void saveTimetable(TimeTable timetable) {
        timetableRepo.save(timetable);
    }
}


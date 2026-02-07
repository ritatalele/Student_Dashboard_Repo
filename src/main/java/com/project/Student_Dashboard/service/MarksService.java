package com.project.Student_Dashboard.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.Student_Dashboard.auth.entity.AuthUser;
import com.project.Student_Dashboard.model.Marks;
import com.project.Student_Dashboard.repo.MarksRepository;
@Service
public class MarksService {

    @Autowired
    private MarksRepository marksRepo;

    //Student dashboard (published results only)
    public List<Marks> getMarksByStudent(AuthUser student) {
        return marksRepo.findByStudentAndPublishedTrue(student);
    }

    //Admin / Faculty – all results of student
    public List<Marks> getAllMarksByStudent(AuthUser student) {
        return marksRepo.findByStudent(student);
    }

    //Admin – all marks
    public List<Marks> getAllMarks() {
        return marksRepo.findAll();
    }
 // STUDENT: only published marks
    public List<Marks> getPublishedMarks(AuthUser student) {
        return marksRepo.findByStudentAndPublishedTrue(student);
    }

    // FACULTY: unpublished marks
    public List<Marks> getUnpublishedMarks() {
        return marksRepo.findByPublishedFalse();
    }

    // FACULTY: publish result
    public void publishMarks(Long marksId) {
        Marks m = marksRepo.findById(marksId)
                .orElseThrow(() -> new RuntimeException("Marks not found"));

        m.setPublished(true);
        marksRepo.save(m);
    }

    public double calculateAverage(List<Marks> marks) {
        if (marks == null || marks.isEmpty()) return 0;
        return marks.stream()
                .mapToInt(Marks::getMarksObtained)
                .average()
                .orElse(0);
    }
}

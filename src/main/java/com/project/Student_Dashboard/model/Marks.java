package com.project.Student_Dashboard.model;

import jakarta.persistence.*;
import java.time.LocalDate;

import com.project.Student_Dashboard.auth.entity.AuthUser;

@Entity
@Table(name = "marks")
public class Marks {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "marks_id")
    private Long marksId;

    @ManyToOne
    @JoinColumn(
        name = "student_id",
        referencedColumnName = "registration_number"
    )
    private AuthUser student;


    private String subject;

    @Column(name = "marks_obtained")
    private int marksObtained;

    @Column(name = "max_marks")
    private int maxMarks;

    @Column(name = "exam_date")
    private LocalDate examDate;

    @Column(name = "published")
    private Boolean published=false;;

    // ===== Getters & Setters =====

    public Long getMarksId() {
        return marksId;
    }

    public void setMarksId(Long marksId) {
        this.marksId = marksId;
    }

    public AuthUser getStudent() {
        return student;
    }

    public void setStudent(AuthUser student) {
        this.student = student;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public int getMarksObtained() {
        return marksObtained;
    }

    public void setMarksObtained(int marksObtained) {
        this.marksObtained = marksObtained;
    }

    public int getMaxMarks() {
        return maxMarks;
    }

    public void setMaxMarks(int maxMarks) {
        this.maxMarks = maxMarks;
    }

    public LocalDate getExamDate() {
        return examDate;
    }

    public void setExamDate(LocalDate examDate) {
        this.examDate = examDate;
    }

    public Boolean isPublished() {
        return published;
    }

    public void setPublished(Boolean published) {
        this.published = published;
    }
}

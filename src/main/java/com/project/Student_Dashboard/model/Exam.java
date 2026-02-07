package com.project.Student_Dashboard.model;

import com.project.Student_Dashboard.auth.entity.AuthUser;

import jakarta.persistence.*;

@Entity
@Table(name = "exam")
public class Exam {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long examId;

    private String examName;
    private String subject;
    private int duration;
    private int totalMarks;

    @ManyToOne
    @JoinColumn(name = "created_by", referencedColumnName = "registration_number")
    private AuthUser createdBy;
    
    @Column(nullable = false)
    private boolean active = false;


	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

	public Long getExamId() {
		return examId;
	}

	public void setExamId(Long examId) {
		this.examId = examId;
	}

	public String getExamName() {
		return examName;
	}

	public void setExamName(String examName) {
		this.examName = examName;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public int getDuration() {
		return duration;
	}

	public void setDuration(int duration) {
		this.duration = duration;
	}

	public int getTotalMarks() {
		return totalMarks;
	}

	public void setTotalMarks(int totalMarks) {
		this.totalMarks = totalMarks;
	}

	public AuthUser getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(AuthUser createdBy) {
		this.createdBy = createdBy;
	}

    
}

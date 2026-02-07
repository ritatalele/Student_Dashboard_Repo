package com.project.Student_Dashboard.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "student")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "student_id")
    private Long studentId;

    private String name;
    
    @Column(unique = true)
    private String email; 
    
    private int marksObtained;

    public Long getStudentId() {
        return studentId;
    }
//    public int getId() {
//        return id;
//    }

    public String getName() {
        return name;
    }
    public String getEmail() {
        return email;
    }
    public int getMarksObtained() {
        return marksObtained;
    }
}


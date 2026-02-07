package com.project.Student_Dashboard;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication(scanBasePackages = "com.project.Student_Dashboard")
@EnableAsync
public class StudentDashboardApplication {

	public static void main(String[] args) {
		SpringApplication.run(StudentDashboardApplication.class, args);
	}
}

package com.project.Student_Dashboard.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.Student_Dashboard.model.Notification;

	public interface NotificationRepository extends JpaRepository<Notification, Long> {

		List<Notification> findTop5ByReceiverRoleOrderByCreatedAtDesc(String role);

		long countByReceiverRoleAndIsReadFalse(String role);
}


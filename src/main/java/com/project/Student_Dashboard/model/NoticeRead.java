package com.project.Student_Dashboard.model;

import java.time.LocalDateTime;

import com.project.Student_Dashboard.auth.entity.AuthUser;

import jakarta.persistence.*;

@Entity
@Table(name = "notice_reads",
       uniqueConstraints = @UniqueConstraint(columnNames = {"notice_id","user_id"}))
public class NoticeRead {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(
        name = "user_id",
        referencedColumnName = "registration_number"
    )
    private AuthUser user;

    @ManyToOne(optional = false)
    @JoinColumn(name = "notice_id",nullable = false)
    private Notice notice;

    @Column(name = "read_at")
    private LocalDateTime readAt = LocalDateTime.now();

    public NoticeRead() {}

    public NoticeRead(AuthUser user, Notice notice) {
        this.user = user;
        this.notice = notice;
        this.readAt = LocalDateTime.now();
    }



    // ----------- Getters & Setters -----------

    public Long getId() {
        return id;
    }

    public AuthUser getUser() {
        return user;
    }

    public void setUser(AuthUser user) {
        this.user = user;
    }

    public Notice getNotice() {
        return notice;
    }

    public void setNotice(Notice notice) {
        this.notice = notice;
    }

    public LocalDateTime getReadAt() {
        return readAt;
    }

    public void setReadAt(LocalDateTime readAt) {
        this.readAt = readAt;
    }
}

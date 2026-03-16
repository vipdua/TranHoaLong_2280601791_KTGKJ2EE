package com.example.TranHoaLong_2280601791_KTGK.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "enrollment")
public class Enrollment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;  // Liên kết với bảng Student

    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;  // Liên kết với bảng Course

    @Column(name = "enroll_date")
    private LocalDateTime enrollDate;  // Thời gian đăng ký (sử dụng LocalDateTime để lưu thời gian)
}
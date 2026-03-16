package com.example.TranHoaLong_2280601791_KTGK.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "course")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "name")
    private String name;

    @Column(name = "image")
    private String image;  // Đường dẫn ảnh

    @Column(name = "credits")
    private int credits;

    @Column(name = "lecturer")
    private String lecturer;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;  // Liên kết với bảng Category
}
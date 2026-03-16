package com.example.TranHoaLong_2280601791_KTGK.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;


import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "student")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int studentId;  // Trường này sẽ là primary key

    @Column(name = "username", nullable = false, unique = true)
    private String username;  // Tên người dùng của sinh viên

    @Column(name = "password", nullable = false)
    private String password;  // Mật khẩu của sinh viên (cần mã hóa khi lưu trữ)

    @Column(name = "email", nullable = false, unique = true)
    private String email;  // Email của sinh viên

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "student_role",  // Bảng trung gian giữa student và role
            joinColumns = @JoinColumn(name = "student_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<Role> roles = new HashSet<>();  // Danh sách các vai trò của sinh viên
}

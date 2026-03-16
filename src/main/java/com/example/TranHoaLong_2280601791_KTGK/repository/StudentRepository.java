package com.example.TranHoaLong_2280601791_KTGK.repository;

import com.example.TranHoaLong_2280601791_KTGK.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Integer> {

    // Tìm sinh viên theo username (tên đăng nhập)
    @Query("SELECT s FROM Student s WHERE s.username = :username")
    Optional<Student> findByUsername(String username);

    // Tìm sinh viên theo email
    @Query("SELECT s FROM Student s WHERE s.email = :email")
    Optional<Student> findByEmail(String email);
}
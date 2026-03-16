package com.example.TranHoaLong_2280601791_KTGK.repository;

import com.example.TranHoaLong_2280601791_KTGK.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course, Integer> {
    // JpaRepository đã cung cấp sẵn phương thức findAll(Pageable pageable)
}
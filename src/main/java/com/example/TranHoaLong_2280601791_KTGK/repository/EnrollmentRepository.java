package com.example.TranHoaLong_2280601791_KTGK.repository;

import com.example.TranHoaLong_2280601791_KTGK.model.Enrollment;
import com.example.TranHoaLong_2280601791_KTGK.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Integer> {
    List<Enrollment> findByStudent(Student student);
}
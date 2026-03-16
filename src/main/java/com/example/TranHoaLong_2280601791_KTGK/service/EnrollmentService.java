package com.example.TranHoaLong_2280601791_KTGK.service;

import com.example.TranHoaLong_2280601791_KTGK.model.Course;
import com.example.TranHoaLong_2280601791_KTGK.model.Enrollment;
import com.example.TranHoaLong_2280601791_KTGK.model.Student;
import com.example.TranHoaLong_2280601791_KTGK.repository.EnrollmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EnrollmentService {

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    public void enrollCourse(Student student, Course course){

        Enrollment enrollment = new Enrollment();

        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setEnrollDate(LocalDateTime.now());

        enrollmentRepository.save(enrollment);
    }

    public List<Enrollment> getStudentCourses(Student student){
        return enrollmentRepository.findByStudent(student);
    }
}
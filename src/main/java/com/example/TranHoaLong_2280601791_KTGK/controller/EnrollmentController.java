package com.example.TranHoaLong_2280601791_KTGK.controller;

import com.example.TranHoaLong_2280601791_KTGK.model.Course;
import com.example.TranHoaLong_2280601791_KTGK.model.Enrollment;
import com.example.TranHoaLong_2280601791_KTGK.model.Student;
import com.example.TranHoaLong_2280601791_KTGK.service.CourseService;
import com.example.TranHoaLong_2280601791_KTGK.service.EnrollmentService;
import com.example.TranHoaLong_2280601791_KTGK.service.StudentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

import java.util.List;

@Controller
@RequestMapping("/enroll")
public class EnrollmentController {

    @Autowired
    private EnrollmentService enrollmentService;

    @Autowired
    private CourseService courseService;

    @Autowired
    private StudentService studentService;

    @PostMapping("/{id}")
    public String enrollCourse(@PathVariable int id, Authentication authentication){

        String username = authentication.getName();

        Student student = studentService.findByUsername(username).get();

        Course course = courseService.getCourseById(id).get();

        enrollmentService.enrollCourse(student, course);

        return "redirect:/courses";
    }

    @GetMapping("/my-courses")
    public String myCourses(Authentication authentication, Model model){

        String username = authentication.getName();

        Student student = studentService.findByUsername(username).get();

        List<Enrollment> enrollments = enrollmentService.getStudentCourses(student);

        model.addAttribute("enrollments", enrollments);

        return "my-courses";
    }
}
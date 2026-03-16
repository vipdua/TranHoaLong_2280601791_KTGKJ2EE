package com.example.TranHoaLong_2280601791_KTGK.controller;

import com.example.TranHoaLong_2280601791_KTGK.model.Course;
import com.example.TranHoaLong_2280601791_KTGK.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StudentCourseController {

    @Autowired
    private CourseService courseService;

    @GetMapping("/courses")
    public String showCourses(Model model) {

        Page<Course> coursePage = courseService.getAllCourses(0,100);

        model.addAttribute("courses", coursePage.getContent());

        return "courses";
    }


}
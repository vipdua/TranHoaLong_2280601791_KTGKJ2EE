package com.example.TranHoaLong_2280601791_KTGK.controller;

import com.example.TranHoaLong_2280601791_KTGK.model.Student;
import com.example.TranHoaLong_2280601791_KTGK.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class StudentController {

    @Autowired
    private StudentService studentService;

    // Hiển thị form đăng ký
    @GetMapping("/register")
    public String showRegisterForm(Model model) {

        model.addAttribute("student", new Student());

        return "register"; // register.html
    }

    // Xử lý đăng ký
    @PostMapping("/register")
    public String register(@ModelAttribute("student") Student student) {

        studentService.registerStudent(student);

        return "redirect:/login";
    }

}
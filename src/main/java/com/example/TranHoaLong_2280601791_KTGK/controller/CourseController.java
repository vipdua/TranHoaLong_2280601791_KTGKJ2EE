package com.example.TranHoaLong_2280601791_KTGK.controller;

import com.example.TranHoaLong_2280601791_KTGK.model.Course;
import com.example.TranHoaLong_2280601791_KTGK.service.CourseService;
import com.example.TranHoaLong_2280601791_KTGK.service.CategoryService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @Autowired
    private CategoryService categoryService;

    private static final int PAGE_SIZE = 5;

    @GetMapping("/home")
    public String home(@RequestParam(defaultValue = "0") int page, Model model) {

        Page<Course> coursePage = courseService.getAllCourses(page, PAGE_SIZE);

        model.addAttribute("coursePage", coursePage);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", coursePage.getTotalPages());

        return "home";
    }

    @GetMapping("/create")
    public String showCreateCourseForm(Model model) {

        model.addAttribute("course", new Course());
        model.addAttribute("categories", categoryService.getAllCategories());

        return "create";
    }

    @PostMapping("/create")
    public String createCourse(@ModelAttribute("course") Course course,
                               @RequestParam(defaultValue = "0") int page) {

        courseService.createCourse(course);

        return "redirect:/admin/home?page=" + page;
    }

    @GetMapping("/update/{id}")
    public String showUpdateForm(@PathVariable int id, Model model) {

        Course course = courseService.getCourseById(id).orElseThrow();

        model.addAttribute("course", course);
        model.addAttribute("categories", categoryService.getAllCategories());

        return "update";
    }

    @PostMapping("/update/{id}")
    public String updateCourse(@PathVariable int id,
                               @ModelAttribute("course") Course course) {

        courseService.updateCourse(id, course);

        return "redirect:/admin/home";
    }

    @PostMapping("/delete/{id}")
    public String deleteCourse(@PathVariable int id) {

        courseService.deleteCourse(id);

        return "redirect:/admin/home";
    }

    // Xem chi tiết học phần
    @GetMapping("/read/{id}")
    public String readCourse(@PathVariable int id, Model model) {

        Course course = courseService.getCourseById(id).orElseThrow();

        model.addAttribute("course", course);

        return "read";
    }
}
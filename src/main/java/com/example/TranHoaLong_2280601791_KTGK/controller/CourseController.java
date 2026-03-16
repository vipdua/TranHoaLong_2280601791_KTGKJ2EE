package com.example.TranHoaLong_2280601791_KTGK.controller;

import com.example.TranHoaLong_2280601791_KTGK.model.Course;
import com.example.TranHoaLong_2280601791_KTGK.model.Category;
import com.example.TranHoaLong_2280601791_KTGK.service.CourseService;
import com.example.TranHoaLong_2280601791_KTGK.service.CategoryService;  // Thêm service cho Category
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

// Controller
@Controller
@RequestMapping("/admin")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @Autowired
    private CategoryService categoryService;

    // Mỗi trang có 5 học phần
    private static final int PAGE_SIZE = 5;

    // Hiển thị trang home với phân trang
    @GetMapping("/home")
    public String home(@RequestParam(defaultValue = "0") int page, Model model) {
        // Lấy danh sách học phần với phân trang
        Page<Course> coursePage = courseService.getAllCourses(page, PAGE_SIZE);

        // Truyền dữ liệu vào model
        model.addAttribute("coursePage", coursePage);

        // Truyền số trang hiện tại và tổng số trang
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", coursePage.getTotalPages());

        return "home";  // Trả về view home.html
    }

    // Hiển thị form tạo mới học phần
    @GetMapping("/create")
    public String showCreateCourseForm(Model model) {
        model.addAttribute("course", new Course());  // Tạo đối tượng Course trống
        model.addAttribute("categories", categoryService.getAllCategories());  // Truyền danh sách Category vào model
        return "create";  // Trả về trang tạo học phần
    }

    // Xử lý tạo mới học phần
    @PostMapping("/create")
    public String createCourse(@ModelAttribute("course") Course course, @RequestParam(defaultValue = "0") int page) {
        courseService.createCourse(course);  // Lưu học phần vào cơ sở dữ liệu
        return "redirect:/admin/home?page=" + page;  // Sau khi tạo thành công, chuyển hướng về trang danh sách học phần và giữ phân trang
    }

    // Cập nhật học phần
    @PostMapping("/update/{id}")
    public String updateCourse(@PathVariable int id, @ModelAttribute("course") Course course) {
        courseService.updateCourse(id, course);  // Cập nhật học phần
        return "redirect:/admin/home";  // Quay lại trang danh sách học phần
    }

    // Xóa học phần
    @PostMapping("/delete/{id}")
    public String deleteCourse(@PathVariable int id) {
        courseService.deleteCourse(id);  // Xóa học phần
        return "redirect:/admin/home";  // Quay lại trang danh sách học phần
    }

}
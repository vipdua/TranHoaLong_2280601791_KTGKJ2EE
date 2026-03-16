package com.example.TranHoaLong_2280601791_KTGK.service;

import com.example.TranHoaLong_2280601791_KTGK.model.Course;
import com.example.TranHoaLong_2280601791_KTGK.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    // Lấy danh sách các học phần với phân trang
    public Page<Course> getAllCourses(int page, int size) {
        Pageable pageable = PageRequest.of(page, size); // Thiết lập phân trang
        return courseRepository.findAll(pageable); // Lấy dữ liệu phân trang từ repository
    }

    // Create Course
    public Course createCourse(Course course) {
        return courseRepository.save(course); // Lưu học phần vào cơ sở dữ liệu
    }

    // Update Course
    public Optional<Course> updateCourse(int id, Course course) {
        Optional<Course> existingCourse = courseRepository.findById(id); // Kiểm tra xem học phần có tồn tại không
        if (existingCourse.isPresent()) {
            Course updatedCourse = existingCourse.get();
            updatedCourse.setName(course.getName());
            updatedCourse.setImage(course.getImage());
            updatedCourse.setCredits(course.getCredits());
            updatedCourse.setLecturer(course.getLecturer());
            updatedCourse.setCategory(course.getCategory());
            return Optional.of(courseRepository.save(updatedCourse)); // Lưu lại học phần đã cập nhật
        }
        return Optional.empty(); // Trả về Optional.empty nếu học phần không tồn tại
    }

    // Delete Course
    public boolean deleteCourse(int id) {
        Optional<Course> existingCourse = courseRepository.findById(id);
        if (existingCourse.isPresent()) {
            courseRepository.delete(existingCourse.get()); // Xóa học phần
            return true;
        }
        return false; // Trả về false nếu học phần không tồn tại
    }

    public Optional<Course> getCourseById(int id){
        return courseRepository.findById(id);
    }
}
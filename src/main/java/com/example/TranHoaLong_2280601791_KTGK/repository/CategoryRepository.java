package com.example.TranHoaLong_2280601791_KTGK.repository;

import com.example.TranHoaLong_2280601791_KTGK.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer> {
    // JpaRepository cung cấp các phương thức cơ bản như findAll(), save(), findById(), deleteById(), v.v.
    // Bạn có thể thêm các phương thức truy vấn tùy chỉnh nếu cần.
}
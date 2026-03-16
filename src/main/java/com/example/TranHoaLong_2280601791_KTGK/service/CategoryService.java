package com.example.TranHoaLong_2280601791_KTGK.service;

import com.example.TranHoaLong_2280601791_KTGK.model.Category;
import com.example.TranHoaLong_2280601791_KTGK.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();  // Lấy tất cả danh mục
    }
}
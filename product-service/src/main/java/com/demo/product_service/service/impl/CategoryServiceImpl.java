package com.demo.product_service.service.impl;

import com.demo.product_service.dto.req.CategoryReq;
import com.demo.product_service.dto.res.CategoryRes;
import com.demo.product_service.entity.Category;
import com.demo.product_service.repository.CategoryRepository;
import com.demo.product_service.service.CategoryService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public List<CategoryRes> getAll(String name) {
        if ("".equals(name)) {
            return categoryRepository.findByAllCategories();
        }
        return categoryRepository.findByNameContainingIgnoreCase(name);
    }

    @Override
    public Category save(CategoryReq data) {
        Category category = new Category();
        category.setName(data.getName());
        category.setDescription(data.getDescription());
        category.setCreatedAt(LocalDateTime.now());

        return categoryRepository.save(category);
    }
}

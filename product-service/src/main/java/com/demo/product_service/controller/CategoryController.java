package com.demo.product_service.controller;

import com.demo.product_service.dto.req.CategoryReq;
import com.demo.product_service.dto.res.ApiResponse;
import com.demo.product_service.dto.res.CategoryRes;
import com.demo.product_service.entity.Category;
import com.demo.product_service.service.CategoryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryService categoryService;


    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse< List<CategoryRes>>> get(@RequestParam(defaultValue = "") String name) {
        List<CategoryRes> all = categoryService.getAll(name);
        ApiResponse< List<CategoryRes>> response = new ApiResponse<>(all, "Category successfully retrieved.");
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity< ApiResponse<Category>> save(@RequestBody CategoryReq data) {
        Category saved = categoryService.save(data);
        ApiResponse<Category> response = new ApiResponse<>(saved, "successful category creation");
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}

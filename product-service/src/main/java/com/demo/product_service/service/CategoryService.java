package com.demo.product_service.service;

import com.demo.product_service.dto.req.CategoryReq;
import com.demo.product_service.dto.res.CategoryRes;
import com.demo.product_service.entity.Category;
import org.springframework.stereotype.Service;

import java.util.List;


public interface CategoryService {
    List<CategoryRes> getAll(String name);
    Category save(CategoryReq data);
}

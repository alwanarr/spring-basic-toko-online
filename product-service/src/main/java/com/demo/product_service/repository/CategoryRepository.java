package com.demo.product_service.repository;

import com.demo.product_service.dto.res.CategoryRes;
import com.demo.product_service.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    List<CategoryRes> findByNameContainingIgnoreCase(String name);

    @Query("SELECT c.name as name, c.description as description, c.createdAt as createdAt, c.updatedAt as updatedAt FROM Category c")
    List<CategoryRes> findByAllCategories();
}

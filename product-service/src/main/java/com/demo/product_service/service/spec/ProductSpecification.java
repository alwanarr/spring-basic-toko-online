package com.demo.product_service.service.spec;

import com.demo.product_service.entity.Product;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;

public class ProductSpecification {

    public static Specification<Product> hasCategoryId(Long categoryId) {
        return ((root, query, criteriaBuilder) -> {
            if (categoryId != null) {
                return criteriaBuilder.equal(root.get("category").get("id"), categoryId);
            }
           return criteriaBuilder.conjunction();
        });
    }

    public static Specification<Product> hasPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
        return (root, query, builder) -> {
            if (minPrice != null && maxPrice != null) {
                return builder.between(root.get("price"), minPrice, maxPrice);
            }
            return builder.conjunction();
        };
    }

    public static Specification<Product> isInStock(Boolean inStock){
        return (root, query, builder) -> {
            if (inStock != null) {
                if (inStock) {
                    return builder.greaterThan(root.get("stockQuantity"), 0);
                }
//                else {
//                    return builder.equal(root.get("stockQuantity"), 0);
//                }
            }
            return builder.conjunction();
        };
    }

    public static Specification<Product> isActive() {
        return (root, query, builder) -> builder.equal(root.get("isActive"), true);
    }

//    public static Specification<Product> withAverageRatingAndReviewCount() {
//
//    }
}

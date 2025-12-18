package com.demo.product_service.dto.res;


import java.time.LocalDateTime;


public interface CategoryRes {
    String getName();
    String getDescription();
    LocalDateTime getCreatedAt();
    LocalDateTime getUpdatedAt();
}


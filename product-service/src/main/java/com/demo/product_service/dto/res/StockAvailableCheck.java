package com.demo.product_service.dto.res;

import java.math.BigDecimal;

public class StockAvailableCheck {

    private Long id;
    private String name;
    private int stockQuantity;
    private BigDecimal price;

    // Konstruktor biasa, untuk pemetaan manual
    public StockAvailableCheck(Long id, String name, int stockQuantity, BigDecimal price) {
        this.id = id;
        this.name = name;
        this.stockQuantity = stockQuantity;
        this.price = price;
    }

    // Getter dan Setter
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}

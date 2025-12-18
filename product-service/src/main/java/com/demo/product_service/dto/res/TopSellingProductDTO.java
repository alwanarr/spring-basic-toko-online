package com.demo.product_service.dto.res;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class TopSellingProductDTO {

    private Long productId;
    private String productName;
    private Integer totalQuantitySold;
    private Integer totalOrders;
    private BigDecimal totalRevenue;
    private BigDecimal averagePrice;


    public TopSellingProductDTO() {
    }

    public TopSellingProductDTO(Long productId, String productName, Integer totalQuantitySold, Integer totalOrders, BigDecimal totalRevenue, BigDecimal averagePrice) {
        this.productId = productId;
        this.productName = productName;
        this.totalQuantitySold = totalQuantitySold;
        this.totalOrders = totalOrders;
        this.totalRevenue = totalRevenue;
        this.averagePrice = averagePrice;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Integer getTotalQuantitySold() {
        return totalQuantitySold;
    }

    public void setTotalQuantitySold(Integer totalQuantitySold) {
        this.totalQuantitySold = totalQuantitySold;
    }

    public Integer getTotalOrders() {
        return totalOrders;
    }

    public void setTotalOrders(Integer totalOrders) {
        this.totalOrders = totalOrders;
    }

    public BigDecimal getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(BigDecimal totalRevenue) {
        this.totalRevenue = totalRevenue;
    }

    public BigDecimal getAveragePrice() {
        return averagePrice;
    }

    public void setAveragePrice(BigDecimal averagePrice) {
        this.averagePrice = averagePrice;
    }



}

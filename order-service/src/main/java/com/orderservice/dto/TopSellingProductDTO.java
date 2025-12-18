package com.orderservice.dto;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.LocalDateTime;

public class TopSellingProductDTO {
    private Long productId;
    private String productName;
    private Integer totalQuantitySold;
    private Integer totalOrders;
    private BigDecimal totalRevenue;
    private BigDecimal averagePrice;
//    private LocalDateTime lastSoldDate;

    private BigDecimal revenuePerOrder;
    private String performanceRating;  // HOT, GOOD, AVERAGE, SLOW
    private Integer rank;

    public TopSellingProductDTO(Long productId, String productName, Integer totalQuantitySold, Integer totalOrders, BigDecimal totalRevenue, BigDecimal averagePrice, BigDecimal revenuePerOrder, String performanceRating, Integer rank) {
        this.productId = productId;
        this.productName = productName;
        this.totalQuantitySold = totalQuantitySold;
        this.totalOrders = totalOrders;
        this.totalRevenue = totalRevenue;
        this.averagePrice = averagePrice;
        this.revenuePerOrder = revenuePerOrder;
        this.performanceRating = performanceRating;
        this.rank = rank;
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



    public BigDecimal getRevenuePerOrder() {
        return revenuePerOrder;
    }

    public void setRevenuePerOrder(BigDecimal revenuePerOrder) {
        this.revenuePerOrder = revenuePerOrder;
    }

    public String getPerformanceRating() {
        return performanceRating;
    }

    public void setPerformanceRating(String performanceRating) {
        this.performanceRating = performanceRating;
    }

    public Integer getRank() {
        return rank;
    }

    public void setRank(Integer rank) {
        this.rank = rank;
    }
}

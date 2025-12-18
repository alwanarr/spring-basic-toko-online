package com.demo.product_service.dto.res;

import java.math.BigDecimal;

public class TopSellingProductEnrichedDTO {
    private Long productId;
    private String productName;
    private Integer totalQuantitySold;
    private Integer totalOrders;
    private BigDecimal totalRevenue;
    private BigDecimal averagePrice;


    private BigDecimal currentPrice;
    private Integer currentStock;
    private String imageUrl;
    private String categoryName;

    public TopSellingProductEnrichedDTO() {
    }

    public TopSellingProductEnrichedDTO(Long productId, String productName, Integer totalQuantitySold, Integer totalOrders, BigDecimal totalRevenue, BigDecimal averagePrice, BigDecimal currentPrice, Integer currentStock, String imageUrl, String categoryName) {
        this.productId = productId;
        this.productName = productName;
        this.totalQuantitySold = totalQuantitySold;
        this.totalOrders = totalOrders;
        this.totalRevenue = totalRevenue;
        this.averagePrice = averagePrice;
        this.currentPrice = currentPrice;
        this.currentStock = currentStock;
        this.imageUrl = imageUrl;
        this.categoryName = categoryName;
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

    public BigDecimal getCurrentPrice() {
        return currentPrice;
    }

    public void setCurrentPrice(BigDecimal currentPrice) {
        this.currentPrice = currentPrice;
    }

    public Integer getCurrentStock() {
        return currentStock;
    }

    public void setCurrentStock(Integer currentStock) {
        this.currentStock = currentStock;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }
}

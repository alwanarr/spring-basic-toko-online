package com.demo.product_service.dto.res;

public class StockUpdateResponse {
    private Long productId;
    private String productName;
    private Integer previousStock;
    private Integer newStock;
    private String message;

    public StockUpdateResponse(Long productId, String productName, Integer previousStock, Integer newStock, String message) {
        this.productId = productId;
        this.productName = productName;
        this.previousStock = previousStock;
        this.newStock = newStock;
        this.message = message;
    }

    public StockUpdateResponse() {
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

    public Integer getPreviousStock() {
        return previousStock;
    }

    public void setPreviousStock(Integer previousStock) {
        this.previousStock = previousStock;
    }

    public Integer getNewStock() {
        return newStock;
    }

    public void setNewStock(Integer newStock) {
        this.newStock = newStock;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}

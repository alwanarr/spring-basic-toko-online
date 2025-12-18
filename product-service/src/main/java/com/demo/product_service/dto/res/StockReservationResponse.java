package com.demo.product_service.dto.res;

import java.util.List;

public class StockReservationResponse {
    private boolean success;
    private String message;
    private List<ReservedProductInfo> products;

    public StockReservationResponse() {
    }

    public StockReservationResponse(boolean success, String message, List<ReservedProductInfo> products) {
        this.success = success;
        this.message = message;
        this.products = products;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<ReservedProductInfo> getProducts() {
        return products;
    }

    public void setProducts(List<ReservedProductInfo> products) {
        this.products = products;
    }
}

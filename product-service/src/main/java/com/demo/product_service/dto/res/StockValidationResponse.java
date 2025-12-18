package com.demo.product_service.dto.res;

import java.util.List;

public class StockValidationResponse {
    private boolean allAvailable;
    private List<StockValidationItem> items;

    public StockValidationResponse() {
    }

    public StockValidationResponse(boolean allAvailable, List<StockValidationItem> items) {
        this.allAvailable = allAvailable;
        this.items = items;
    }

    public boolean isAllAvailable() {
        return allAvailable;
    }

    public void setAllAvailable(boolean allAvailable) {
        this.allAvailable = allAvailable;
    }

    public List<StockValidationItem> getItems() {
        return items;
    }

    public void setItems(List<StockValidationItem> items) {
        this.items = items;
    }
}

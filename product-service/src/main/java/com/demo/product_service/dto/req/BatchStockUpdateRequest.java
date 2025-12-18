package com.demo.product_service.dto.req;

import java.util.List;

public class BatchStockUpdateRequest {
    private List<StockUpdateRequest> items;

    public BatchStockUpdateRequest(List<StockUpdateRequest> items) {
        this.items = items;
    }

    public BatchStockUpdateRequest() {
    }

    public List<StockUpdateRequest> getItems() {
        return items;
    }

    public void setItems(List<StockUpdateRequest> items) {
        this.items = items;
    }
}

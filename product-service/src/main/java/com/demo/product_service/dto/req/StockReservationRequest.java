package com.demo.product_service.dto.req;

import java.util.List;

public class StockReservationRequest {
    private List<StockReservationItem> items;

    public StockReservationRequest(List<StockReservationItem> items) {
        this.items = items;
    }

    public StockReservationRequest() {
    }

    public List<StockReservationItem> getItems() {
        return items;
    }

    public void setItems(List<StockReservationItem> items) {
        this.items = items;
    }
}

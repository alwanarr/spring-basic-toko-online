package com.demo.product_service.service;

import com.demo.product_service.dto.req.StockReservationRequest;
import com.demo.product_service.dto.req.StockUpdateRequest;
import com.demo.product_service.dto.res.StockReservationResponse;
import com.demo.product_service.dto.res.StockUpdateResponse;
import com.demo.product_service.dto.res.StockValidationResponse;

import java.util.List;

public interface ProductStockService {
    StockUpdateResponse decreseStock(Long productId, int quantity);
    StockValidationResponse validateStockAvailability(List<StockUpdateRequest> requests);
    StockUpdateResponse increaseStock(Long productId, int quantity);
    StockReservationResponse reserveStock(StockReservationRequest request);

}

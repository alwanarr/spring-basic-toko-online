package com.orderservice.controller;


import com.orderservice.dto.*;
import com.orderservice.entity.OrderStatus;
import com.orderservice.service.OrderAnalyticsService;
import com.orderservice.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {
    private final OrderAnalyticsService orderAnalyticsService;

    private final OrderService orderService;

    public OrderController(OrderAnalyticsService orderAnalyticsService, OrderService orderService) {
        this.orderAnalyticsService = orderAnalyticsService;
        this.orderService = orderService;
    }

    @GetMapping("/top-selling-products")
    public ResponseEntity<List<TopSellingProductDTO>> getTopSellingProducts(
            @RequestParam(defaultValue = "30") int period,
            @RequestParam(defaultValue = "10") int limit
    ) {
        List<TopSellingProductDTO> products = orderAnalyticsService.getTopSellingProducts(period, limit);
        return ResponseEntity.ok(products);
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<ApiResponse<PageResponse<List<CustomerOrderDTO>>>> getCustomerOrders(
            @PathVariable Long customerId,
            @RequestParam(required = false) OrderStatus status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        PageResponse<List<CustomerOrderDTO>> result = orderService.customerOrder(customerId, status.name(), size, page);
        ApiResponse<PageResponse<List<CustomerOrderDTO>>> response = new ApiResponse<>(result, "Success");
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<CreateOrderResponse> createOrder(
            @RequestBody CreateOrderRequest request
    ) {
        CreateOrderResponse response = orderService.createOrder(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}

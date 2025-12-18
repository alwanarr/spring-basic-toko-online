package com.orderservice.service;

import com.orderservice.dto.*;
import com.orderservice.entity.Order;
import com.orderservice.entity.OrderItem;
import com.orderservice.entity.OrderStatus;
import com.orderservice.repository.OrderItemRepository;
import com.orderservice.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    private final ProductServiceClient productServiceClient;

    private final OrderItemRepository orderItemRepository;


    public OrderService(OrderRepository orderRepository, ProductServiceClient productServiceClient, OrderItemRepository orderItemRepository) {
        this.orderRepository = orderRepository;
        this.productServiceClient = productServiceClient;
        this.orderItemRepository = orderItemRepository;
    }

    public PageResponse<List<CustomerOrderDTO>> customerOrder(Long customerId, String orderStatus, int size, int page) {

        long totalElements = orderRepository.countCustomerWithFilters(customerId, orderStatus);


        int totalPages = (int) Math.ceil((double) totalElements / size);
        int offset = page * size;

        List<Object[]> orderCustomer = orderRepository.findByCustomerIdWithFilter(customerId, orderStatus, size, offset);

        List<CustomerOrderDTO> orderCUstomerList = orderCustomer.stream().map(row -> new CustomerOrderDTO(
                (Long) row[0],                             // id
                (String) row[1],                           // orderNumber
                ((Timestamp) row[2]).toLocalDateTime(),                    // orderDate
                (String) row[3],                           // status
                (BigDecimal) row[4],                       // totalAmount
                (String) row[5],                           // paymentMethod
                (Long) row[6]                              // itemCount
        )).collect(Collectors.toList());

        return new PageResponse<>(orderCUstomerList, totalElements, totalPages, page, size);
    }

    public CreateOrderResponse createOrder(CreateOrderRequest request) {
        List<StockReservationItem> items = request.getItems().stream()
                .map(item -> new StockReservationItem(item.getProductId(), item.getQuantity()))
                .collect(Collectors.toList());

        StockReservationResponse reservation = productServiceClient.reserveStock(
                new StockReservationRequest(items)
        );

        if (!reservation.isSuccess()) {
            throw new RuntimeException(reservation.getMessage());
        }

        BigDecimal totalAmount = reservation.getProducts().stream()
                .map(ReservedProductInfo::getSubTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Order order = new Order();
        order.setOrderNumber("ORD-" + System.currentTimeMillis());
        order.setCustomerId(request.getCustomerId());
        order.setOrderDate(LocalDateTime.now());
        order.setStatus(OrderStatus.PENDING);
        order.setTotalAmount(new BigDecimal("0"));
        order.setPaymentMethod(request.getPaymentMethod());
        order.setShippingAddress(request.getShippingAddress());
        order.setCreatedAt(LocalDateTime.now());
        order.setSubtotal(totalAmount);
        order.setUpdatedAt(LocalDateTime.now());

        order = orderRepository.save(order);

        final Order savedOrder = order;
        List<OrderItem> orderItems = reservation.getProducts().stream()
                .map(product -> {
                    OrderItem item = new OrderItem();
                    item.setOrder(savedOrder);
                    item.setProductId(product.getProductId());
                    item.setProductName(product.getProductName());
                    item.setQuantity(product.getQuantity());
                    item.setUnitPrice(product.getUnitPrice());
                    item.setSubtotal(product.getSubTotal());
                    item.setCreatedAt(LocalDateTime.now());
                    return item;
                })
                .collect(Collectors.toList());

        orderItemRepository.saveAll(orderItems);

        CreateOrderResponse response = new CreateOrderResponse();
        response.setOrderId(order.getId());
        response.setOrderNumber(order.getOrderNumber());
        response.setSubtotal(totalAmount);
        response.setMessage("Order created successfully");
        return response;
    }

    private void validateOrderRequest(CreateOrderRequest request) {
        if (request.getCustomerId() == null) {
            throw new IllegalArgumentException("Customer ID is required");
        }
        if (request.getItems() == null || request.getItems().isEmpty()) {
            throw new IllegalArgumentException("Order must have at least one item");
        }
        if (request.getShippingAddress() == null || request.getShippingAddress().isBlank()) {
            throw new IllegalArgumentException("Shipping address is required");
        }

        request.getItems().forEach(item -> {
            if (item.getQuantity() <= 0) {
                throw new IllegalArgumentException("Quantity must be positive");
            }
        });
    }

    private String generateOrderNumber() {
        return "ORD-" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
    }
}

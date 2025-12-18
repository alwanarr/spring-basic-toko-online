package com.orderservice.service;

import com.orderservice.dto.TopSellingProductDTO;
import com.orderservice.repository.OrderItemRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Service
public class OrderAnalyticsService {
    private final OrderItemRepository orderItemRepository;

    public OrderAnalyticsService(OrderItemRepository orderItemRepository) {
        this.orderItemRepository = orderItemRepository;
    }

    public List<TopSellingProductDTO> getTopSellingProducts(int period, int limit) {
        // Calculate start date
        LocalDateTime startDate = LocalDateTime.now().minusDays(period);

        System.out.println("startData : " + startDate);

        List<Object[]> results = orderItemRepository.findTopSellingProducts(startDate, limit);

        List<TopSellingProductDTO> products = results.stream()
                .map(row -> new TopSellingProductDTO(
                        ((Number) row[0]).longValue(),           // product_id
                        (String) row[1],                         // product_name
                        ((Number) row[2]).intValue(),            // total_quantity_sold
                        ((Number) row[3]).intValue(),            // total_orders
                        new BigDecimal(row[4].toString()),       // total_revenue
                        new BigDecimal(row[5].toString()),       // average_price
                        null,
                        null,
                        null
                ))
                .collect(Collectors.toList());

        // Java Stream - Calculate additional metrics
        return calculateProductMetrics(products);
    }

    private List<TopSellingProductDTO> calculateProductMetrics(List<TopSellingProductDTO> products) {
        // Calculate statistics for performance rating
        BigDecimal totalRevenue = products.stream()
                .map(TopSellingProductDTO::getTotalRevenue)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal avgRevenue = totalRevenue.divide(
                BigDecimal.valueOf(products.size()),
                2,
                RoundingMode.HALF_UP
        );

        // Stream to add calculated fields
        AtomicInteger rank = new AtomicInteger(1);

        return products.stream()
                .peek(product -> {
                    // Calculate revenue per order
                    BigDecimal revenuePerOrder = product.getTotalRevenue()
                            .divide(
                                    BigDecimal.valueOf(product.getTotalOrders()),
                                    2,
                                    RoundingMode.HALF_UP
                            );
                    product.setRevenuePerOrder(revenuePerOrder);

                    // Calculate performance rating
                    String rating = calculatePerformanceRating(
                            product.getTotalRevenue(),
                            avgRevenue
                    );
                    product.setPerformanceRating(rating);

                    product.setRank(rank.getAndIncrement());
                })
                .collect(Collectors.toList());
    }

    private String calculatePerformanceRating(BigDecimal revenue, BigDecimal avgRevenue) {
        BigDecimal ratio = revenue.divide(avgRevenue, 2, RoundingMode.HALF_UP);

        if (ratio.compareTo(BigDecimal.valueOf(1.5)) >= 0) {
            return "HOT";
        } else if (ratio.compareTo(BigDecimal.valueOf(1.0)) >= 0) {
            return "GOOD";
        } else if (ratio.compareTo(BigDecimal.valueOf(0.5)) >= 0) {
            return "AVERAGE";
        } else {
            return "SLOW";
        }
    }
}

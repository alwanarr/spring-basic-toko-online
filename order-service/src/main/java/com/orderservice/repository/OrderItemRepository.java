package com.orderservice.repository;

import com.orderservice.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
    @Query(value = """
        SELECT 
            oi.product_id,
            oi.product_name,
            SUM(oi.quantity) as total_quantity_sold,
            COUNT(DISTINCT oi.order_id) as total_orders,
            SUM(oi.subtotal) as total_revenue,
            AVG(oi.unit_price) as average_price
        FROM order_items oi
        JOIN orders o ON oi.order_id = o.id
        WHERE o.status IN ('PAID', 'PROCESSING', 'SHIPPED', 'DELIVERED')
        AND o.order_date >= :startDate
        GROUP BY oi.product_id, oi.product_name
        ORDER BY total_revenue DESC
        LIMIT :limit
        """, nativeQuery = true)
    List<Object[]> findTopSellingProducts(
            @Param("startDate") LocalDateTime startDate,
            @Param("limit") int limit
    );
}

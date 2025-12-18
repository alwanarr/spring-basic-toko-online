package com.orderservice.repository;

import com.orderservice.dto.CustomerOrderDTO;
import com.orderservice.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    @Query(value = """
                    SELECT DISTINCT
                o.id as id,
                o.order_number as orderNumber,
                o.order_date as orderDate,
                o.status as status,
                o.total_amount as totalAmount,
                o.payment_method as paymentMethod, 
                COUNT(oi.id) OVER (PARTITION BY o.id) as item_count
            FROM orders o
            LEFT JOIN order_items oi ON o.id = oi.order_id
            WHERE o.customer_id = :customerId
            AND (:status IS NULL OR o.status = :status)
            ORDER BY o.order_date DESC
            LIMIT :size OFFSET :offset
            """, nativeQuery = true)
    List<Object[]> findByCustomerIdWithFilter(
            @Param("customerId") Long customerId,
            @Param("status") String status,
            @Param("size") int size,
            @Param("offset") int offset
    );

    @Query(value = """
            SELECT DISTINCT
                            COUNT(DISTINCT o.id)
                        FROM orders o
                        LEFT JOIN order_items oi ON o.id = oi.order_id
                        WHERE o.customer_id = :customerId
                        AND (:status IS NULL OR o.status = :status)
            """, nativeQuery = true)
    long countCustomerWithFilters(
            @Param("customerId") Long customerId,
            @Param("status") String status
    );
}

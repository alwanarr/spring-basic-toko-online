package com.demo.product_service.repository;

import com.demo.product_service.dto.res.StockAvailableCheck;
import com.demo.product_service.entity.Product;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long>, JpaSpecificationExecutor<Product> {

    @Query(value = """
        SELECT COUNT(DISTINCT p.id)
        FROM products p
        JOIN categories c on c.id = p.category_id
        LEFT JOIN product_reviews pr ON p.id = pr.product_id
        WHERE (:categoryId IS NULL OR p.category_id = :categoryId)
        AND (:minPrice IS NULL OR p.price >= :minPrice)
        AND (:maxPrice IS NULL OR p.price <= :maxPrice)
        AND (:inStockOnly = false OR p.stock_quantity > 0)
        AND p.is_active = true
        """, nativeQuery = true)
    long countProductsWithFilters(
            @Param("categoryId") Long categoryId,
            @Param("minPrice") BigDecimal minPrice,
            @Param("maxPrice") BigDecimal maxPrice,
            @Param("inStockOnly") boolean inStockOnly
    );
    @Query(value = """
             SELECT
               p.id,
               c.name,
               p.sku,
               p.name,
               p.description,
               p.price,
               p.stock_quantity,
               p.min_stock_level,
               p.image_url,
               p.is_active,
               COALESCE(AVG(pr.rating), 0) as average_rating,
               COUNT(pr.id) as review_count,
               p.created_at,
               p.updated_at
           FROM       products        p
           JOIN       categories      c   on c.id = p.category_id
           LEFT JOIN product_reviews  pr  ON p.id = pr.product_id
           WHERE (:categoryId IS NULL OR p.category_id = :categoryId)
           AND (:minPrice IS NULL OR p.price >= :minPrice)
           AND (:maxPrice IS NULL OR p.price <= :maxPrice)
           AND (:inStockOnly = false OR p.stock_quantity > 0)
           AND p.is_active = true
           GROUP BY p.id, p.category_id, p.sku, p.name, p.description,\s
                    p.price, p.stock_quantity, p.min_stock_level,\s
                    p.image_url, p.is_active, p.created_at, p.updated_at
           ORDER BY p.created_at DESC
           LIMIT :size OFFSET :offset
            """, nativeQuery = true)
    List<Object[]> findProductWithRating(
            @Param("categoryId") Long categoryId,
            @Param("minPrice") BigDecimal minPrice,
            @Param("maxPrice") BigDecimal maxPrice,
            @Param("inStockOnly") boolean inStockOnly,
            @Param("size") int size,
            @Param("offset") int offset
    );

    @Query(value = """
             SELECT
               p.id,
               c.name,
               p.sku,
               p.name,
               p.description,
               p.price,
               p.stock_quantity,
               p.min_stock_level,
               p.image_url,
               p.is_active,
               COALESCE(AVG(pr.rating), 0) as average_rating,
               COUNT(pr.id) as review_count,
               p.created_at,
               p.updated_at
           FROM       products        p
           JOIN       categories      c   on c.id = p.category_id
           LEFT JOIN product_reviews  pr  ON p.id = pr.product_id
           WHERE p.id = :id
            """, nativeQuery = true)
    List<Object[]> findProductById(@Param("id") Long id);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT p FROM Product p WHERE p.id = :id")
    Optional<Product> findByIdWithLock(@Param("id") Long id);

    @Query(value = """
        SELECT p.id as id, p.name as name, p.stock_quantity as stockQuantity, p.price as price
        FROM products p
        WHERE p.id IN (:productIds)
        AND p.is_active = true
        """, nativeQuery = true)
    List<Object[]> findByIdsForStockCheck(@Param("productIds") List<Long> productIds);

    @Modifying
    @Query(value = """
        UPDATE products 
        SET stock_quantity = stock_quantity - :quantity
        WHERE id = :productId 
        AND stock_quantity >= :quantity
        """, nativeQuery = true)
    int decrementStock(@Param("productId") Long productId, @Param("quantity") int quantity);
}

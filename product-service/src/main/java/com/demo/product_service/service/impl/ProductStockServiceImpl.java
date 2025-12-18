package com.demo.product_service.service.impl;

import com.demo.product_service.dto.req.StockReservationItem;
import com.demo.product_service.dto.req.StockReservationRequest;
import com.demo.product_service.dto.req.StockUpdateRequest;
import com.demo.product_service.dto.res.*;
import com.demo.product_service.entity.Product;
import com.demo.product_service.repository.ProductRepository;
import com.demo.product_service.service.ProductStockService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ProductStockServiceImpl implements ProductStockService {

    private final ProductRepository repository;

    public ProductStockServiceImpl(ProductRepository repository) {
        this.repository = repository;
    }


    @Transactional
    public StockUpdateResponse decreseStock(Long productId, int quantity) {
        Product product = repository.findByIdWithLock(productId)
                .orElseThrow(() -> new RuntimeException("Product Not Found"));

        if (product.getStockQuantity() < quantity) {
            throw new RuntimeException(String.format("Insufficient stock. Requested: %d, Available: %d",
                    quantity, product.getStockQuantity()));
        }

        int previousStock = product.getStockQuantity();

        product.setStockQuantity(previousStock - quantity);
        repository.save(product);

        return new StockUpdateResponse(
                productId,
                product.getName(),
                previousStock,
                product.getStockQuantity(),
                "Stock decreased successfully"
        );
    }


    public StockValidationResponse validateStockAvailability(List<StockUpdateRequest> requests) {
        List<Long> productIds = requests.stream()
                .map(StockUpdateRequest::getProductId)
                .toList();

        List<Object[]> products = repository.findByIdsForStockCheck(productIds);
        Map<Long, Object[]> productMap = products.stream()
                .collect(Collectors.toMap(
                        row -> ((Number) row[0]).longValue(),
                        row -> row
                ));
        List<StockValidationItem> validationItems = requests.stream()
                .map(request -> {
                    Object[] productData = productMap.get(request.getProductId());

                    if (productData == null) {
                        return new StockValidationItem(
                                request.getProductId(),
                                "Unknown Product",
                                request.getQuantity(),
                                0,
                                false
                        );
                    }

                    String productName = (String) productData[1];
                    Integer availableStock = ((Number) productData[2]).intValue();
                    boolean isAvailable = availableStock >= request.getQuantity();

                    return new StockValidationItem(
                            request.getProductId(),
                            productName,
                            request.getQuantity(),
                            availableStock,
                            isAvailable
                    );
                })
                .collect(Collectors.toList());

        boolean allAvailable = validationItems.stream()
                .allMatch(StockValidationItem::isAvailable);

        return new StockValidationResponse(allAvailable, validationItems);
    }

    @Transactional
    public StockUpdateResponse increaseStock(Long productId, int quantity) {
        Product product = repository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        int previousStock = product.getStockQuantity();
        product.setStockQuantity(previousStock + quantity);
        repository.save(product);

        return new StockUpdateResponse(
                productId,
                product.getName(),
                previousStock,
                product.getStockQuantity(),
                "Stock increased successfully"
        );
    }

    @Transactional
    public StockReservationResponse reserveStock(StockReservationRequest request) {
        List<ReservedProductInfo> reservedProducts = new ArrayList<>();

        for (StockReservationItem item : request.getItems()) {
            Product product = repository.findById(item.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found: " + item.getProductId()));

            if (product.getStockQuantity() < item.getQuantity()) {
                return new StockReservationResponse(
                        false,
                        "Insufficient stock for " + product.getName(),
                        null
                );
            }

            // Atomic decrement
            int updated = repository.decrementStock(item.getProductId(), item.getQuantity());

            if (updated == 0) {
                return new StockReservationResponse(
                        false,
                        "Failed to reserve stock for " + product.getName(),
                        null
                );
            }

            BigDecimal subtotal = product.getPrice()
                    .multiply(BigDecimal.valueOf(item.getQuantity()));




            // Add to response
            reservedProducts.add( new ReservedProductInfo(
                    product.getId(), product.getName(), product.getStockQuantity(), product.getPrice(), subtotal
            ));
        }

        return new StockReservationResponse(true, "Success", reservedProducts);
    }
}

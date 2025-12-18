package com.demo.product_service.service.impl;

import com.demo.product_service.dto.req.ProductCreateDTO;
import com.demo.product_service.dto.req.ProductFilter;
import com.demo.product_service.dto.res.PageResponse;
import com.demo.product_service.dto.res.ProductDTO;
import com.demo.product_service.dto.res.TopSellingProductDTO;
import com.demo.product_service.dto.res.TopSellingProductEnrichedDTO;
import com.demo.product_service.entity.Category;
import com.demo.product_service.entity.Product;
import com.demo.product_service.repository.CategoryRepository;
import com.demo.product_service.repository.ProductRepository;
import com.demo.product_service.service.OrderServiceClient;
import com.demo.product_service.service.ProductService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    private final CategoryRepository categoryRepository;

    private final OrderServiceClient orderServiceClient;

    public ProductServiceImpl(ProductRepository productRepository, CategoryRepository categoryRepository, OrderServiceClient orderServiceClient) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
        this.orderServiceClient = orderServiceClient;
    }

    @Override
    public PageResponse<List<ProductDTO>> getFilteredProducts(ProductFilter filter) {

        long totalElements = productRepository.countProductsWithFilters(
                filter.getCategoryId(),
                filter.getMinPrice(),
                filter.getMaxPrice(),
                filter.getInStock()
        );

        int size = filter.getSize();
        int page = filter.getPage();

        int totalPages = (int) Math.ceil((double) totalElements / size);
        int offset = page * size;

        List<Object[]> productWithRating = productRepository.findProductWithRating(
                filter.getCategoryId(),
                filter.getMinPrice(),
                filter.getMaxPrice(),
                filter.getInStock(),
                size,
                offset
        );
        List<ProductDTO> products = productWithRating.stream()
                .map(row -> mapToProductDTO(row))
                .collect(Collectors.toList());

        return new PageResponse<>(products, totalElements, totalPages, page, size);
    }

    @Override
    public  List<ProductDTO> getProductById(Long id) {


        List<Object[]> productById = productRepository.findProductById(id);
        List<ProductDTO> collect = productById.stream()
                .map(row -> mapToProductDTO(row))
                .collect(Collectors.toList());

        return collect;
    }

    @Override
    public Product createProduct(ProductCreateDTO productCreateDTO) {
        Category category = categoryRepository.findById(productCreateDTO.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        Product product = new Product();
        product.setCategory(category);
        product.setSku(productCreateDTO.getSku());
        product.setName(productCreateDTO.getName());
        product.setDescription(productCreateDTO.getDescription());
        product.setPrice(productCreateDTO.getPrice());
        product.setStockQuantity(productCreateDTO.getStockQuantity());
        product.setMinStockLevel(productCreateDTO.getMinStockLevel());
        product.setImageUrl(productCreateDTO.getImageUrl());
        product.setActive(productCreateDTO.getActive());

        return productRepository.save(product);
    }

    private ProductDTO mapToProductDTO(Object[] row) {
        return new ProductDTO( (Long) row[0], (String) row[1],
                (String) row[2],                         // sku
                (String) row[3],                         // name
                (String) row[4],                         // description
                new BigDecimal(row[5].toString()),       // price
                ((Number) row[6]).intValue(),            // stock_quantity
                ((Number) row[7]).intValue(),            // min_stock_level
                (String) row[8],                         // image_url
                (Boolean) row[9],                        // is_active
                ((Number) row[10]).doubleValue(),        // average_rating
                ((Number) row[11]).longValue(),          // review_count
                (Timestamp) row[12],                     // created_at
                (Timestamp) row[13]                      // updated_at)
        );
    }

    public List<TopSellingProductEnrichedDTO> getTopSellingProductsEnriched(int period, int limit) {


        // Call Order Service
        List<TopSellingProductDTO> metrics = orderServiceClient.getTopSellingProducts(period, limit);

        List<Long> productIds = metrics.stream()
                .map(TopSellingProductDTO::getProductId)
                .toList();

        List<Product> products = productRepository.findAllById(productIds);

        Map<Long, Product> productMap = products.stream()
                .collect(Collectors.toMap(Product::getId, p -> p));

        return metrics.stream()
                .map(metric -> {
                    Product product = productMap.get(metric.getProductId());

                    return new TopSellingProductEnrichedDTO(
                            metric.getProductId(),
                            metric.getProductName(),
                            metric.getTotalQuantitySold(),
                            metric.getTotalOrders(),
                            metric.getTotalRevenue(),
                            metric.getAveragePrice(),
                            product != null ? product.getPrice() : null,
                            product != null ? product.getStockQuantity() : null,
                            product != null ? product.getImageUrl() : null,
                            product != null ? product.getCategory().getName() : null
                    );
                })
                .collect(Collectors.toList());
    }
}

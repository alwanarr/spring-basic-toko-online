package com.demo.product_service.controller;

import com.demo.product_service.dto.req.*;
import com.demo.product_service.dto.res.*;
import com.demo.product_service.entity.Product;
import com.demo.product_service.service.ProductService;

import com.demo.product_service.service.ProductStockService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    private final ProductStockService productStockService;

    public ProductController(ProductService productService, ProductStockService productStockService) {
        this.productService = productService;
        this.productStockService = productStockService;
    }

    @GetMapping
    public Object filter(@RequestParam(required = false) Long categoryId,
                         @RequestParam(required = false) BigDecimal minPrice,
                         @RequestParam(required = false) BigDecimal maxPrice,
                         @RequestParam(required = true) Boolean inStockOnly,
                         @RequestParam(defaultValue = "0") int page,
                         @RequestParam(defaultValue = "10") int size) {

        ProductFilter filter = new ProductFilter(categoryId, minPrice, maxPrice, inStockOnly, page, size);
        PageResponse<List<ProductDTO>> filteredProducts = productService.getFilteredProducts(filter);
        ApiResponse<PageResponse<List<ProductDTO>>> response = new ApiResponse<>(filteredProducts, "Success");
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity getProduct(@PathVariable Long id) {
        List<ProductDTO> product = productService.getProductById(id);
        ApiResponse<List<ProductDTO>> result = new ApiResponse<>(product, "Success");
        return new ResponseEntity(result, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Product> createProduct(@Valid @RequestBody ProductCreateDTO productCreateDTO, BindingResult bindingResult) {
        System.out.println(bindingResult.hasErrors());
        Product createdProduct = productService.createProduct(productCreateDTO);
        ApiResponse<Long> result = new ApiResponse<>(createdProduct.getId(), "Success");
        return new ResponseEntity<>(createdProduct, HttpStatus.CREATED);
    }

    @GetMapping("/top-selling-by-revenue")
    public ResponseEntity<ApiResponse<List<TopSellingProductEnrichedDTO>>> getTopSellingEnriched(
            @RequestParam(defaultValue = "30") int period,
            @RequestParam(defaultValue = "10") int limit
    ) {
        List<TopSellingProductEnrichedDTO> products =
                productService.getTopSellingProductsEnriched(period, limit);
        ApiResponse<List<TopSellingProductEnrichedDTO>> result = new ApiResponse<>(products, "Success");

        return ResponseEntity.ok(result);
    }

    @PostMapping("/validate-stock")
    public ResponseEntity<ApiResponse<StockValidationResponse>> validateStock(
            @RequestBody BatchStockUpdateRequest request
    ) {
        StockValidationResponse response = productStockService.validateStockAvailability(
                request.getItems()
        );
        ApiResponse<StockValidationResponse> result = new ApiResponse<>(response, "Success");

        return ResponseEntity.ok(result);
    }

    @PostMapping("/decrease-stock")
    public ResponseEntity<ApiResponse<List<StockUpdateResponse>>> decreaseStock(
            @RequestBody BatchStockUpdateRequest request
    ) {
        List<StockUpdateResponse> responses = new ArrayList<>();
        for (StockUpdateRequest item : request.getItems()) {
            responses.add(productStockService.decreseStock(
                    item.getProductId(), item.getQuantity()
            ));
        }
        ApiResponse<List<StockUpdateResponse>> result = new ApiResponse<>(responses, "Success");
        return ResponseEntity.ok(result);
    }

    @PostMapping("/increase-stock")
    public ResponseEntity<List<StockUpdateResponse>> increaseStock(
            @RequestBody BatchStockUpdateRequest request
    ) {
        List<StockUpdateResponse> responses = new ArrayList<>();
        for (StockUpdateRequest item : request.getItems()) {
            responses.add(productStockService.increaseStock(item.getProductId(), item.getQuantity()));
        }
        return ResponseEntity.ok(responses);
    }

    @PostMapping("/reserve-stock")
    public ResponseEntity<StockReservationResponse> reserveStock(
            @RequestBody StockReservationRequest request
    ) {
        StockReservationResponse response = productStockService.reserveStock(request);

        if (!response.isSuccess()) {
            return ResponseEntity.badRequest().body(response);
        }

        return ResponseEntity.ok(response);
    }
}

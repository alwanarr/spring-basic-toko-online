package com.demo.product_service.service;

import com.demo.product_service.dto.req.ProductCreateDTO;
import com.demo.product_service.dto.req.ProductFilter;
import com.demo.product_service.dto.res.PageResponse;
import com.demo.product_service.dto.res.ProductDTO;
import com.demo.product_service.dto.res.TopSellingProductEnrichedDTO;
import com.demo.product_service.entity.Product;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ProductService {
    PageResponse<List<ProductDTO>> getFilteredProducts(ProductFilter param);
    List<ProductDTO> getProductById(Long id);

    Product createProduct(ProductCreateDTO productCreateDTO);
    List<TopSellingProductEnrichedDTO> getTopSellingProductsEnriched(int period, int limit);
}

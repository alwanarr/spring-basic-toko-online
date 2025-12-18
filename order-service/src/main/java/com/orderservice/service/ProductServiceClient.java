package com.orderservice.service;

import com.orderservice.dto.*;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class ProductServiceClient {

    private final RestTemplate restTemplate;

    public ProductServiceClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public StockValidationResponse validateStock(List<StockUpdateRequest> items) {
        String url =  "http://PRODUCT-SERVICE/api/products/validate-stock";

        BatchStockUpdateRequest request = new BatchStockUpdateRequest(items);

        try {
            ResponseEntity<StockValidationResponse> response = restTemplate.postForEntity(
                    url,
                    request,
                    StockValidationResponse.class
            );
            return response.getBody();
        } catch (Exception e) {
            throw new RuntimeException("Failed to validate stock: " + e.getMessage(), e);
        }
    }

    public List<StockUpdateResponse> decreaseStock(List<StockUpdateRequest> items) {
        String url = "http://PRODUCT-SERVICE/api/products/decrease-stock";

        BatchStockUpdateRequest request = new BatchStockUpdateRequest(items);

        try {
            ResponseEntity<List<StockUpdateResponse>> response = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    new HttpEntity<>(request),
                    new ParameterizedTypeReference<List<StockUpdateResponse>>() {}
            );
            return response.getBody();
        } catch (HttpClientErrorException.BadRequest e) {
            throw new  RuntimeException("Insufficient stock for one or more products");
        } catch (Exception e) {
            throw new RuntimeException("Failed to decrease stock: " + e.getMessage(), e);
        }
    }

    public List<StockUpdateResponse> increaseStock(List<StockUpdateRequest> items) {
        String url = "http://PRODUCT-SERVICE/api/products/increase-stock";

        BatchStockUpdateRequest request = new BatchStockUpdateRequest(items);

        try {
            ResponseEntity<List<StockUpdateResponse>> response = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    new HttpEntity<>(request),
                    new ParameterizedTypeReference<List<StockUpdateResponse>>() {}
            );
            return response.getBody();
        } catch (Exception e) {
            throw new RuntimeException("Failed to increase stock: " + e.getMessage(), e);
        }
    }

    public StockReservationResponse reserveStock(StockReservationRequest request) {
        String url = "http://PRODUCT-SERVICE//api/products/reserve-stock";

        ResponseEntity<StockReservationResponse> response = restTemplate.postForEntity(
                url,
                request,
                StockReservationResponse.class
        );

        return response.getBody();
    }
}

package com.demo.product_service.service;




import com.demo.product_service.dto.res.TopSellingProductDTO;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;


import java.util.List;

@Service
public class OrderServiceClient {

    private final RestTemplate restTemplate;

    public OrderServiceClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<TopSellingProductDTO> getTopSellingProducts(int period, int limit) {
        String url = String.format(
                "http://localhost:8083/api/v1/orders/top-selling-products?period=%s&limit=%s",
                period, limit
        );
        ResponseEntity<List<TopSellingProductDTO>> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<TopSellingProductDTO>>() {}
        );

        return response.getBody();
    }
}

package com.example.order.client;

import com.example.order.dto.Product;
import com.example.order.dto.ProductResponseDTO;
import com.example.order.exception.ProductNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class ProductClient {

    @Autowired
    private RestTemplate restTemplate;

    public ProductResponseDTO getProductById(Long productId) {

        String url = "http://localhost:8082/api/product/" + productId;

        try {
            return restTemplate.getForObject(url, ProductResponseDTO.class);
        } catch (org.springframework.web.client.HttpClientErrorException.NotFound ex) {
            throw new ProductNotFoundException("Product not found with id: " + productId);
        }
    }
}
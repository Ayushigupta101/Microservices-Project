package com.microservice.ProductService.service;

import com.microservice.ProductService.model.ProductRequest;
import com.microservice.ProductService.model.ProductResponse;

public interface ProductService {
    long addProduct(ProductRequest productRequest);

    ProductResponse getProductById(long productId);


    void reduceQuantity(long productId, long quantity);
}

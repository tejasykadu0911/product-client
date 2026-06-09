package com.ecommerce.product.client;

import com.ecommerce.product.dto.ProductResponse;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

@HttpExchange
public interface ProductClient {

    @GetExchange("/api/products/{id}")
    ProductResponse findById(@PathVariable Long id);
}
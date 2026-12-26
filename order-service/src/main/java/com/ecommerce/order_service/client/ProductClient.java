package com.ecommerce.order_service.client;

import com.ecommerce.order_service.dto.PlantDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "PRODUCT-SERVICE")
public interface ProductClient {

    @GetMapping("/api/products/{id}")
    PlantDto getProductById(@PathVariable("id") Long id);
}

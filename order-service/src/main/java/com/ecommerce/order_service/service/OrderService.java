package com.ecommerce.order_service.service;

import com.ecommerce.order_service.client.ProductClient;
import com.ecommerce.order_service.client.UserClient;
import com.ecommerce.order_service.dto.PlantDto;
import com.ecommerce.order_service.entity.Order;
import com.ecommerce.order_service.exception.OrderNotFoundException;
import com.ecommerce.order_service.repository.OrderRepository;
import org.springframework.cloud.client.circuitbreaker.CircuitBreaker;
import org.springframework.cloud.client.circuitbreaker.CircuitBreakerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository repository;
    private final ProductClient productClient;
    private final UserClient userClient;
    private final CircuitBreakerFactory<?, ?> circuitBreakerFactory;

    public OrderService(
            OrderRepository repository,
            ProductClient productClient,
            UserClient userClient,
            CircuitBreakerFactory<?, ?>circuitBreakerFactory) {
        this.repository = repository;
        this.productClient = productClient;
        this.userClient = userClient;
        this.circuitBreakerFactory = circuitBreakerFactory;
    }

    public Order placeOrder(Order order) {
        CircuitBreaker cb = circuitBreakerFactory.create("orderExternalCalls");

        return cb.run(() -> {
            // 1. Verify user exists (OpenFeign -> USER-SERVICE)
            userClient.getUserById(order.getUserId());

            // 2. Get real plant price (OpenFeign -> PRODUCT-SERVICE)
            PlantDto plant = productClient.getProductById(order.getPlantId());

            // 3. Auto-calculate total price
            order.setTotalPrice(plant.getPrice() * order.getQuantity());
            order.setStatus("PLACED");
            order.setOrderDate(LocalDateTime.now());
            return repository.save(order);
        }, throwable -> {
            // Resilience4j fallback if USER-SERVICE or PRODUCT-SERVICE is down
            order.setStatus("PENDING_VERIFICATION");
            order.setOrderDate(LocalDateTime.now());
            return repository.save(order);
        });
    }

    public List<Order> getAllOrders() {
        return repository.findAll();
    }

    public Order getOrderById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException(id));
    }

    public Order updateOrderStatus(Long id, String status) {
        Order order = getOrderById(id);
        order.setStatus(status.toUpperCase());
        return repository.save(order);
    }
}
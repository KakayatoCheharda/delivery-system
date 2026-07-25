package com.delivery.controller;

import com.delivery.entity.Order;
import com.delivery.repository.OrderRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderRepository orderRepository;

    public OrderController(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @GetMapping("/{code}")
    public Order getOrder(@PathVariable Integer code) {
        return orderRepository.findByCode(code).orElse(null);
    }

    @GetMapping
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @GetMapping("/client/{phone}")
    public List<Order> getOrdersByClient(@PathVariable String phone) {
        return orderRepository.findByClientPhone(phone);
    }

    @GetMapping("/client/{phone}/active")
    public List<Order> getActiveOrdersByClient(@PathVariable String phone) {
        return orderRepository.findActiveOrdersByClient(phone);
    }

    @GetMapping("/status/{status}")
    public List<Order> getOrdersByStatus(@PathVariable String status) {
        return orderRepository.findByStatus(status);
    }

    @GetMapping("/me")
    public String getCurrentUser(org.springframework.security.core.Authentication auth) {
        return "Current user: " + auth.getName();
    }
}
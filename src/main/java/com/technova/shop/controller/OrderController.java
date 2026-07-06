package com.technova.shop.controller;

import com.technova.shop.dto.OrderDTO;
import com.technova.shop.dto.OrderRequest;
import com.technova.shop.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderDTO> createOrder(@Valid @RequestBody OrderRequest orderRequest, Authentication authentication) {
        String username = authentication.getName();
        OrderDTO createdOrder = orderService.createOrder(orderRequest, username);
        return new ResponseEntity<>(createdOrder, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<OrderDTO>> getOrderHistory(Authentication authentication) {
        String username = authentication.getName();
        List<OrderDTO> history = orderService.getOrdersForUser(username);
        return ResponseEntity.ok(history);
    }
}

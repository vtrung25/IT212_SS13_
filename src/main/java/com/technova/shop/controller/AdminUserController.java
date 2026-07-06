package com.technova.shop.controller;

import com.technova.shop.dto.OrderDTO;
import com.technova.shop.entity.User;
import com.technova.shop.service.OrderService;
import com.technova.shop.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/admin")
public class AdminUserController {

    @Autowired
    private UserService userService;

    @Autowired
    private OrderService orderService;

    @GetMapping("/users")
    public ResponseEntity<List<Map<String, Object>>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        
        List<Map<String, Object>> response = users.stream().map(user -> {
            Map<String, Object> map = new HashMap<>();
            map.put("id", user.getId());
            map.put("username", user.getUsername());
            map.put("email", user.getEmail());
            map.put("phone", user.getPhone());
            map.put("fullName", user.getFullName());
            map.put("role", user.getRole().getRoleName());
            map.put("createdAt", user.getCreatedAt());
            return map;
        }).collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

    @PutMapping("/users/{id}/role")
    public ResponseEntity<?> updateUserRole(@PathVariable Long id, @RequestBody Map<String, String> body) {
        String roleName = body.get("role");
        if (roleName == null || roleName.isBlank()) {
            throw new IllegalArgumentException("Role name cannot be blank");
        }

        User updatedUser = userService.updateUserRole(id, roleName);
        return ResponseEntity.ok(Map.of(
                "message", "User role updated successfully!",
                "username", updatedUser.getUsername(),
                "role", updatedUser.getRole().getRoleName()
        ));
    }

    @GetMapping("/orders")
    public ResponseEntity<Map<String, Object>> getAdminOrdersAndStats() {
        List<OrderDTO> orders = orderService.getAllOrders();

        BigDecimal totalRevenue = orders.stream()
                .map(OrderDTO::getTotalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Map<String, Object> response = new HashMap<>();
        response.put("totalOrders", orders.size());
        response.put("totalRevenue", totalRevenue);
        response.put("orders", orders);

        return ResponseEntity.ok(response);
    }
}

package com.technova.shop.service;

import com.technova.shop.dto.OrderDTO;
import com.technova.shop.dto.OrderRequest;
import java.util.List;

public interface OrderService {
    OrderDTO createOrder(OrderRequest request, String username);
    List<OrderDTO> getOrdersForUser(String username);
    List<OrderDTO> getAllOrders();
}

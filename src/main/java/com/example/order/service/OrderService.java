package com.example.order.service;

import com.example.order.dto.CreateOrderRequest;
import com.example.order.dto.OrderResponse;

import java.util.List;

public interface OrderService {
    OrderResponse addOrder(CreateOrderRequest orderRequest);

    OrderResponse updateOrderStatus(String id, String status);

    void deleteOrder(String id);

    OrderResponse getOrderById(String id);

    List<OrderResponse> getAllOrders();
}

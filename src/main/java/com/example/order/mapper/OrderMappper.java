package com.example.order.mapper;

import com.example.order.dto.CreateOrderRequest;
import com.example.order.dto.OrderResponse;
import com.example.order.model.Order;
import org.springframework.stereotype.Component;

@Component
public class OrderMappper {

    public Order toEntity(CreateOrderRequest createOrderRequest) {
        Order order = new Order();
        order.setProductId(createOrderRequest.getProductId());
        order.setQuantity(createOrderRequest.getQuantity());
        return order;
    }

    public OrderResponse toResponse(Order order) {
       OrderResponse orderResponse = new OrderResponse();
         orderResponse.setId(order.getId());
            orderResponse.setProductId(order.getProductId());
            orderResponse.setQuantity(order.getQuantity());
            orderResponse.setTotalPrice(order.getTotalPrice());
            orderResponse.setStatus(order.getStatus());
            orderResponse.setOrderDate(order.getOrderDate());
            return orderResponse;
    }
}

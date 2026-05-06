package com.example.order.serviceImpl;

import com.example.order.client.ProductClient;
import com.example.order.dto.CreateOrderRequest;
import com.example.order.dto.OrderResponse;
import com.example.order.dto.Product;
import com.example.order.dto.ProductResponseDTO;
import com.example.order.exception.OrderNotFoundException;
import com.example.order.exception.ProductNotFoundException;
import com.example.order.mapper.OrderMappper;
import com.example.order.model.Order;
import com.example.order.repository.OrderRepository;
import com.example.order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductClient productClient;
    @Autowired
    private OrderMappper orderMappper;

    @Override
    public OrderResponse addOrder(CreateOrderRequest orderRequest) {

        Order order = orderMappper.toEntity(orderRequest);

        ProductResponseDTO product = productClient.getProductById(order.getProductId());

        double totalPrice = product.getPrice() * order.getQuantity();
        order.setTotalPrice(totalPrice);
        order.setStatus("CREATED");
        order.setOrderDate(LocalDateTime.now());

        Order savedOrder = orderRepository.save(order);

        return orderMappper.toResponse(savedOrder);
    }


    @Override
    public OrderResponse updateOrderStatus(String id, String status) {

        Order existingOrder = orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException("Order not found with id: " + id));

        existingOrder.setStatus(status);

        Order updatedOrder = orderRepository.save(existingOrder);

        return orderMappper.toResponse(updatedOrder);
    }

    @Override
    public void deleteOrder(String id) {
        Order existingOrder = orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException("Order not found with id: " + id));
        orderRepository.delete(existingOrder);
    }

    @Override
    public OrderResponse getOrderById(String id) {
        Order existingOrder = orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException("Order not found with id: " + id));
        return orderMappper.toResponse(existingOrder);
    }

    @Override
    public List<OrderResponse> getAllOrders() {
        List<Order> orders = orderRepository.findAll();

        return orders.stream()
                .map(orderMappper::toResponse)
                .collect(Collectors.toList());
    }
}

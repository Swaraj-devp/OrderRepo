package com.example.order.Controller;

import com.example.order.dto.CreateOrderRequest;
import com.example.order.dto.OrderResponse;
import com.example.order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/order")
public class OrderController {


    @Autowired
    private OrderService orderService;


    @PostMapping
    public ResponseEntity<OrderResponse> addOrder(@Valid @RequestBody CreateOrderRequest orderRequest) {

        OrderResponse orderResponse = orderService.addOrder(orderRequest);

        return ResponseEntity.ok(orderResponse);
    }

    @PutMapping("/{id}")
    public ResponseEntity<OrderResponse> updateOrderStatus(@PathVariable String id, String status) {

        OrderResponse orderResponse = orderService.updateOrderStatus(id, status);

        return ResponseEntity.ok(orderResponse);
    }

    @DeleteMapping
    public ResponseEntity<String> deleteOrder(@RequestParam  String id) {
        orderService.deleteOrder(id);
        return ResponseEntity.ok("Order with id " + id + " deleted successfully");
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponse> getOrderById(@PathVariable String id) {
        OrderResponse orderResponse = orderService.getOrderById(id);
        return ResponseEntity.ok(orderResponse);
    }

    @GetMapping
    public ResponseEntity<List<OrderResponse>> getAllOrders() {
        List<OrderResponse> orderResponses = orderService.getAllOrders();
        return ResponseEntity.ok(orderResponses);
    }

}

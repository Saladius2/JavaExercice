package com.orderhub.monolith.controller;

import com.orderhub.monolith.domain.Order;
import com.orderhub.monolith.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/orders")
    public ResponseEntity createOrder(@RequestBody Map<String, Object> request) {
        String customerId = (String) request.get("customerId");
        List<Map<String, Object>> items = (List<Map<String, Object>>) request.get("items");

        double total = 0;
        for (Map<String, Object> item : items) {
            total += (Double) item.get("price") * (Integer) item.get("qty");
        }

        Order order = orderService.saveOrder(customerId, items, total);
        return ResponseEntity.ok(order);
    }

    @GetMapping("/orders/{id}")
    public Order getOrder(@PathVariable String id) {
        return orderService.findById(id);
    }
}

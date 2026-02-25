package com.orderhub.monolith.controller;

import com.orderhub.monolith.domain.Order;
import com.orderhub.monolith.dto.CreateOrderCommand;
import com.orderhub.monolith.dto.OrderDTO;
import com.orderhub.monolith.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/orders")
    public CompletableFuture<ResponseEntity<OrderDTO>> createOrder(@Valid @RequestBody CreateOrderCommand command) {
        return orderService.createOrderAsync(command)
                .thenApply(ResponseEntity::ok);
    }

    @GetMapping("/orders/{id}")
    public Order getOrder(@PathVariable String id) {
        return orderService.findById(id);
    }
}

package com.orderhub.monolith.service;

import com.orderhub.monolith.domain.*;
import com.orderhub.monolith.dto.CreateOrderCommand;
import com.orderhub.monolith.dto.OrderDTO;
import com.orderhub.monolith.dto.OrderMapper;
import com.orderhub.monolith.repository.CustomerRepository;
import com.orderhub.monolith.repository.OrderRepository;
import com.orderhub.monolith.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CustomerRepository customerRepository;

    public CompletableFuture<OrderDTO> createOrderAsync(CreateOrderCommand command) {
        return CompletableFuture.supplyAsync(() -> {
            Customer customer = customerRepository.findById(command.customerId()).get();

            Order order = new Order();
            order.setCustomerId(customer.getId());
            order.setStatus(OrderStatus.PENDING);
            order.setCreatedAt(Instant.now());

            BigDecimal total = BigDecimal.ZERO;
            List<OrderLine> lines = new ArrayList<OrderLine>();
            for (CreateOrderCommand.Item item : command.items()) {
                String productId = item.productId();
                Product product = productRepository.findById(productId).get();

                OrderLine line = new OrderLine();
                line.setProductId(productId);
                line.setProductName(product.getName());
                line.setPrice(item.unitPrice());
                line.setQuantity(item.quantity());
                lines.add(line);

                total = total.add(item.unitPrice().multiply(BigDecimal.valueOf(item.quantity())));
            }
            order.setLines(lines);
            order.setTotal(total);

            Order saved = orderRepository.save(order);
            return OrderMapper.toDTO(saved);
        });
    }

    public Order findById(String id) {
        return orderRepository.findById(id).orElse(null);
    }
}

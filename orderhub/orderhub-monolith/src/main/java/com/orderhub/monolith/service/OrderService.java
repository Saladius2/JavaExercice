package com.orderhub.monolith.service;

import com.orderhub.monolith.domain.*;
import com.orderhub.monolith.repository.CustomerRepository;
import com.orderhub.monolith.repository.OrderRepository;
import com.orderhub.monolith.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CustomerRepository customerRepository;

    public Order saveOrder(String customerId, List<Map<String, Object>> items, double total) {
        Customer customer = customerRepository.findById(customerId).get();

        Order order = new Order();
        order.setCustomerId(customerId);
        order.setTotal(total);
        order.setStatus("PENDING");
        order.setCreatedAt(new Date());

        List<OrderLine> lines = new ArrayList<OrderLine>();
        for (Map<String, Object> item : items) {
            String productId = (String) item.get("productId");
            Product product = productRepository.findById(productId).get();

            OrderLine line = new OrderLine();
            line.setProductId(productId);
            line.setProductName(product.getName());
            line.setPrice((Double) item.get("price"));
            line.setQuantity((Integer) item.get("qty"));
            lines.add(line);
        }
        order.setLines(lines);

        return orderRepository.save(order);
    }

    public Order findById(String id) {
        return orderRepository.findById(id).orElse(null);
    }
}

package com.orderhub.orderservice.api;

import com.orderhub.commons.event.OrderCreatedEvent;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class OrderResource {

    private final KafkaTemplate<String, OrderCreatedEvent> kafkaTemplate;
    private final String orderCreatedTopic;

    public OrderResource(
            KafkaTemplate<String, OrderCreatedEvent> kafkaTemplate,
            @Value("${orderhub.kafka.topics.order-created:order.created}") String orderCreatedTopic
    ) {
        this.kafkaTemplate = kafkaTemplate;
        this.orderCreatedTopic = orderCreatedTopic;
    }

    @PostMapping("/orders")
    public Map<String, Object> createOrder(@Valid @RequestBody CreateOrderRequest request) {
        String orderId = UUID.randomUUID().toString();

        OrderCreatedEvent event = new OrderCreatedEvent(
                orderId,
                request.customerId(),
                request.total(),
                "EUR",
                Instant.now()
        );

        kafkaTemplate.send(orderCreatedTopic, orderId, event);

        return Map.of("orderId", orderId, "status", "PUBLISHED");
    }
}

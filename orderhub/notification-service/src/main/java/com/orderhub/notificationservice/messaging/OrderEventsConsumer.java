package com.orderhub.notificationservice.messaging;

import com.orderhub.commons.event.OrderCreatedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class OrderEventsConsumer {

    @KafkaListener(topics = "${orderhub.kafka.topics.order-created:order.created}")
    public void onOrderCreated(OrderCreatedEvent event) {
        System.out.println("[notification-service] received order.created: orderId=" + event.orderId() + ", customerId=" + event.customerId());
    }
}

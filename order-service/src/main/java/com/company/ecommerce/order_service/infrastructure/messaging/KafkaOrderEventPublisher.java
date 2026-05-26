package com.company.ecommerce.order_service.infrastructure.messaging;

import com.company.ecommerce.order_service.application.ports.OrderEventPublisher;
import com.company.ecommerce.order_service.domain.event.OrderCreatedEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class KafkaOrderEventPublisher implements OrderEventPublisher {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public KafkaOrderEventPublisher(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public void publishOrderCreatedEvent(OrderCreatedEvent event) {
        System.out.println("Kafka'ya mesaj gönderiliyor: " + event);
        kafkaTemplate.send("order-created-topic", event.orderId(), event);
        System.out.println("Mesaj gönderildi");
    }
}

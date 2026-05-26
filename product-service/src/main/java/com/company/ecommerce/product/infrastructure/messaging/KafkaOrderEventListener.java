package com.company.ecommerce.product.infrastructure.messaging;

import com.company.ecommerce.product.application.service.ProductUseCase;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaOrderEventListener {
    private final ProductUseCase productUseCase;
    public KafkaOrderEventListener(ProductUseCase productUseCase) {
        this.productUseCase = productUseCase;
    }

    @KafkaListener(topics = "order-created-topic", groupId = "product-group")
    public void handleOrderCreatedEvent(OrderCreatedEvent event){
        System.out.println("Kafka mesajı alındı: " + event);
        productUseCase.decreaseStock(event.productId(), event.quantity());
    }

}

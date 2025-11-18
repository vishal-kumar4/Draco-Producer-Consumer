package com.example.Draco.Service;

import com.example.Draco.Events.*;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

@Service
public class ProductConsumerService {

    @KafkaListener(topics = Topics.PRODUCT_CREATED, groupId = "draco-consumer")
    public void consumeProductCreated(@Payload ProductCreatedEvent event) {
        System.out.println("Product created: " + event);
    }

    @KafkaListener(topics = Topics.PRODUCT_UPDATED, groupId = "draco-consumer")
    public void consumeProductUpdated(@Payload ProductUpdatedEvent event) {
        System.out.println("Product updated: " + event);
    }

    @KafkaListener(topics = Topics.PRODUCT_DELETED, groupId = "draco-consumer")
    public void consumeProductDeleted(@Payload ProductDeletedEvent event) {
        System.out.println("Product deleted: " + event.getProductId());
    }
}


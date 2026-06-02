package com.ecommerce.inventory.consumer;

import com.ecommerce.inventory.dto.OrderEvent;
import com.ecommerce.inventory.service.InventoryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class OrderEventConsumer {

    private static final Logger log = LoggerFactory.getLogger(OrderEventConsumer.class);

    private final InventoryService inventoryService;

    public OrderEventConsumer(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @KafkaListener(topics = "order-events", groupId = "inventory-group")
    public void consumeOrderEvent(OrderEvent orderEvent) {
        log.info("Received OrderEvent for Order Number: {}", orderEvent.getOrderNumber());

        boolean isStockReserved = inventoryService.checkAndDecrementStock(
                orderEvent.getProductSku(), 
                orderEvent.getQuantity()
        );

        if (isStockReserved) {
            log.info("Stock reserved successfully for Order {}", orderEvent.getOrderNumber());
        } else {
            log.warn("Failed to reserve stock for Order {}. Product SKU: {}, Requested: {}", 
                    orderEvent.getOrderNumber(), orderEvent.getProductSku(), orderEvent.getQuantity());
        }
    }
}

package com.ecommerce.order.controller;

import com.ecommerce.order.dto.OrderEvent;
import com.ecommerce.order.dto.OrderRequest;
import com.ecommerce.order.model.Order;
import com.ecommerce.order.repository.OrderRepository;
import com.ecommerce.order.service.OrderProducerService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderRepository orderRepository;
    private final OrderProducerService orderProducerService;

    public OrderController(OrderRepository orderRepository, OrderProducerService orderProducerService) {
        this.orderRepository = orderRepository;
        this.orderProducerService = orderProducerService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Order placeOrder(@RequestBody OrderRequest orderRequest) {
        Order order = new Order();
        order.setOrderNumber(UUID.randomUUID().toString());
        order.setProductSku(orderRequest.getProductSku());
        order.setPrice(orderRequest.getPrice());
        order.setQuantity(orderRequest.getQuantity());
        order.setStatus("PENDING");

        Order savedOrder = orderRepository.save(order);

        OrderEvent orderEvent = new OrderEvent(
                savedOrder.getOrderNumber(),
                savedOrder.getProductSku(),
                savedOrder.getQuantity()
        );
        orderProducerService.sendOrderEvent(orderEvent);

        return savedOrder;
    }
}

package com.example.orderapp.controller;

import com.example.orderapp.model.OrderRequest;
import org.springframework.web.bind.annotation.*;
import software.amazon.awssdk.services.eventbridge.EventBridgeClient;
import software.amazon.awssdk.services.eventbridge.model.PutEventsRequest;
import software.amazon.awssdk.services.eventbridge.model.PutEventsRequestEntry;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final EventBridgeClient eventBridgeClient = EventBridgeClient.builder().build();

    @PostMapping
    public String createOrder(@RequestBody OrderRequest order) {
        String eventDetail = String.format("{\"orderId\": \"%s\", \"status\": \"CREATED\"}", order.getOrderId());

        PutEventsRequestEntry entry = PutEventsRequestEntry.builder()
                .source("com.mycompany.orders")
                .detailType("OrderCreated")
                .detail(eventDetail)
                .eventBusName("default")
                .build();

        eventBridgeClient.putEvents(PutEventsRequest.builder().entries(entry).build());
        return "Order " + order.getOrderId() + " sent to EventBridge!";
    }
}

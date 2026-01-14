package com.example.orderapp.model;
import lombok.Data;

@Data
public class OrderRequest {
    private String orderId;
    private String product;
    private int quantity;
}

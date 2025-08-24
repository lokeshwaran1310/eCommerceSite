package com.example.eCommerceSite.exceptions;

public class OrderItemNotFoundException extends RuntimeException {
    public OrderItemNotFoundException(String message) {
        super(message);
    }
    
    public OrderItemNotFoundException(Long id) {
        super("Order item not found with id: " + id);
    }
}
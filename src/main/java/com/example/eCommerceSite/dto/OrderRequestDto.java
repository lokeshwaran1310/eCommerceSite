package com.example.eCommerceSite.dto;

import java.time.LocalDate;
import java.util.List;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.Valid;

public class OrderRequestDto {
    @NotNull(message = "Order date is required")
    private LocalDate orderDate;
    
    @NotBlank(message = "Status is required")
    private String status;
    
    @NotNull(message = "User ID is required")
    private Long userId;
    
    @Valid
    private List<OrderItemRequestDto> orderItems;

    public OrderRequestDto() {}

    public OrderRequestDto(LocalDate orderDate, String status, Long userId, List<OrderItemRequestDto> orderItems) {
        this.orderDate = orderDate;
        this.status = status;
        this.userId = userId;
        this.orderItems = orderItems;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public List<OrderItemRequestDto> getOrderItems() {
        return orderItems;
    }

    public void setOrderItems(List<OrderItemRequestDto> orderItems) {
        this.orderItems = orderItems;
    }
}
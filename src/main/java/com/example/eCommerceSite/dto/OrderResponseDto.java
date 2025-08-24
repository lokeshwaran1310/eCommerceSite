package com.example.eCommerceSite.dto;

import java.time.LocalDate;
import java.util.List;

public class OrderResponseDto {
    private Long id;
    private LocalDate orderDate;
    private String status;
    private Long userId;
    private List<OrderItemResponseDto> orderItems;

    public OrderResponseDto() {}

    public OrderResponseDto(Long id, LocalDate orderDate, String status, Long userId, List<OrderItemResponseDto> orderItems) {
        this.id = id;
        this.orderDate = orderDate;
        this.status = status;
        this.userId = userId;
        this.orderItems = orderItems;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public List<OrderItemResponseDto> getOrderItems() {
        return orderItems;
    }

    public void setOrderItems(List<OrderItemResponseDto> orderItems) {
        this.orderItems = orderItems;
    }
}
package com.example.eCommerceSite.dto;

public class OrderItemResponseDto {
    private Long id;
    private int quantity;
    private ProductResponseDto product;
    private Long orderId;

    public OrderItemResponseDto() {}

    public OrderItemResponseDto(Long id, int quantity, ProductResponseDto product, Long orderId) {
        this.id = id;
        this.quantity = quantity;
        this.product = product;
        this.orderId = orderId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public ProductResponseDto getProduct() {
        return product;
    }

    public void setProduct(ProductResponseDto product) {
        this.product = product;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }
}
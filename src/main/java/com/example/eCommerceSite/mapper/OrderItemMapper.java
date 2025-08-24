package com.example.eCommerceSite.mapper;

import com.example.eCommerceSite.dto.OrderItemRequestDto;
import com.example.eCommerceSite.dto.OrderItemResponseDto;
import com.example.eCommerceSite.entity.OrderItem;

public class OrderItemMapper {

    public static OrderItem toEntity(OrderItemRequestDto dto) {
        OrderItem orderItem = new OrderItem();
        orderItem.setQuantity(dto.getQuantity());
        return orderItem;
    }

    public static OrderItemResponseDto toResponseDto(OrderItem orderItem) {
        Long orderId = orderItem.getOrder() != null ? orderItem.getOrder().getId() : null;
        return new OrderItemResponseDto(
                orderItem.getId(),
                orderItem.getQuantity(),
                ProductMapper.toResponseDto(orderItem.getProduct()),
                orderId
        );
    }

    public static void updateEntity(OrderItem orderItem, OrderItemRequestDto dto) {
        orderItem.setQuantity(dto.getQuantity());
    }
}
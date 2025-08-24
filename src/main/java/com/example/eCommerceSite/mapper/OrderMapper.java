package com.example.eCommerceSite.mapper;

import java.util.List;
import java.util.stream.Collectors;

import com.example.eCommerceSite.dto.OrderItemResponseDto;
import com.example.eCommerceSite.dto.OrderRequestDto;
import com.example.eCommerceSite.dto.OrderResponseDto;
import com.example.eCommerceSite.entity.Order;

public class OrderMapper {

    public static Order toEntity(OrderRequestDto dto) {
        Order order = new Order();
        order.setOrderDate(dto.getOrderDate());
        order.setStatus(dto.getStatus());
        return order;
    }

    public static OrderResponseDto toResponseDto(Order order) {
        List<OrderItemResponseDto> orderItemDtos = null;
        if (order.getOrderItems() != null) {
            orderItemDtos = order.getOrderItems().stream()
                    .map(OrderItemMapper::toResponseDto)
                    .collect(Collectors.toList());
        }

        Long userId = order.getUser() != null ? order.getUser().getId() : null;

        return new OrderResponseDto(
                order.getId(),
                order.getOrderDate(),
                order.getStatus(),
                userId,
                orderItemDtos
        );
    }

    public static void updateEntity(Order order, OrderRequestDto dto) {
        order.setOrderDate(dto.getOrderDate());
        order.setStatus(dto.getStatus());
    }
}
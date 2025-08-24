package com.example.eCommerceSite.service;

import java.util.List;
import com.example.eCommerceSite.dto.OrderItemRequestDto;
import com.example.eCommerceSite.dto.OrderItemResponseDto;

public interface OrderItemService {
    OrderItemResponseDto createOrderItem(OrderItemRequestDto orderItemRequestDto);
    OrderItemResponseDto getOrderItemById(Long id);
    OrderItemResponseDto updateOrderItem(Long id, OrderItemRequestDto orderItemRequestDto);
    String deleteOrderItem(Long id);
    List<OrderItemResponseDto> getOrderItemsByOrderId(Long orderId);
    List<OrderItemResponseDto> getOrderItemsByProductId(Long productId);
}
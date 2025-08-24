package com.example.eCommerceSite.service;

import java.time.LocalDate;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.example.eCommerceSite.dto.OrderRequestDto;
import com.example.eCommerceSite.dto.OrderResponseDto;

public interface OrderService {
    OrderResponseDto createOrder(OrderRequestDto orderRequestDto);
    OrderResponseDto getOrderById(Long id);
    OrderResponseDto updateOrder(Long id, OrderRequestDto orderRequestDto);
    String deleteOrder(Long id);
    Page<OrderResponseDto> getAllOrdersByPage(Pageable pageable);
    List<OrderResponseDto> getOrdersByUserId(Long userId);
    List<OrderResponseDto> getOrdersByStatus(String status);
    List<OrderResponseDto> getOrdersByDateRange(LocalDate startDate, LocalDate endDate);
    List<OrderResponseDto> getOrdersForUserInDateRange(Long userId, LocalDate startDate, LocalDate endDate);
}
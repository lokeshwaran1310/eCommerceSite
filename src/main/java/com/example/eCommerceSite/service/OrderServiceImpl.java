package com.example.eCommerceSite.service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.eCommerceSite.dto.OrderRequestDto;
import com.example.eCommerceSite.dto.OrderResponseDto;
import com.example.eCommerceSite.entity.Order;
import com.example.eCommerceSite.entity.User;
import com.example.eCommerceSite.exceptions.InvalidDataException;
import com.example.eCommerceSite.exceptions.OrderNotFoundException;
import com.example.eCommerceSite.exceptions.UserNotFoundException;
import com.example.eCommerceSite.mapper.OrderMapper;
import com.example.eCommerceSite.repository.OrderRepo;
import com.example.eCommerceSite.repository.UserRepo;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepo orderRepo;
    
    @Autowired
    private UserRepo userRepo;

    @Transactional
    public OrderResponseDto createOrder(OrderRequestDto orderRequestDto) {
        validateOrderRequest(orderRequestDto);
        
        User user = userRepo.findById(orderRequestDto.getUserId())
                .orElseThrow(() -> new UserNotFoundException(orderRequestDto.getUserId()));
        
        Order order = OrderMapper.toEntity(orderRequestDto);
        order.setUser(user);
        orderRepo.save(order);
        return OrderMapper.toResponseDto(order);
    }

    public OrderResponseDto getOrderById(Long id) {
        if (id == null || id <= 0) {
            throw new InvalidDataException("Invalid order ID: " + id);
        }
        
        Order order = orderRepo.findById(id)
                .orElseThrow(() -> new OrderNotFoundException(id));
        return OrderMapper.toResponseDto(order);
    }

    public OrderResponseDto updateOrder(Long id, OrderRequestDto orderRequestDto) {
        if (id == null || id <= 0) {
            throw new InvalidDataException("Invalid order ID: " + id);
        }
        
        validateOrderRequest(orderRequestDto);
        
        Order order = orderRepo.findById(id)
                .orElseThrow(() -> new OrderNotFoundException(id));
        
        OrderMapper.updateEntity(order, orderRequestDto);
        orderRepo.save(order);
        return OrderMapper.toResponseDto(order);
    }

    public String deleteOrder(Long id) {
        if (id == null || id <= 0) {
            throw new InvalidDataException("Invalid order ID: " + id);
        }
        
        if (!orderRepo.existsById(id)) {
            throw new OrderNotFoundException(id);
        }
        
        orderRepo.deleteById(id);
        return "Order deleted successfully";
    }

    public Page<OrderResponseDto> getAllOrdersByPage(Pageable pageable) {
        Page<Order> orderPage = orderRepo.findAll(pageable);
        return orderPage.map(OrderMapper::toResponseDto);
    }

    public List<OrderResponseDto> getOrdersByUserId(Long userId) {
        List<Order> orders = orderRepo.findByUserId(userId);
        return orders.stream()
                .map(OrderMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    public List<OrderResponseDto> getOrdersByStatus(String status) {
        List<Order> orders = orderRepo.findByStatus(status);
        return orders.stream()
                .map(OrderMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    public List<OrderResponseDto> getOrdersByDateRange(LocalDate startDate, LocalDate endDate) {
        List<Order> orders = orderRepo.findByOrderDateBetween(startDate, endDate);
        return orders.stream()
                .map(OrderMapper::toResponseDto)
                .collect(Collectors.toList());
    }
    
    public List<OrderResponseDto> getOrdersForUserInDateRange(Long userId, LocalDate startDate, LocalDate endDate) {
        List<Order> orders = orderRepo.findOrdersForUserInDateRange(userId, startDate, endDate);
        return orders.stream()
                .map(OrderMapper::toResponseDto)
                .collect(Collectors.toList());
    }
    
    private void validateOrderRequest(OrderRequestDto orderRequestDto) {
        if (orderRequestDto == null) {
            throw new InvalidDataException("Order request cannot be null");
        }
        
        if (orderRequestDto.getUserId() == null || orderRequestDto.getUserId() <= 0) {
            throw new InvalidDataException("Valid user ID is required");
        }
        
        if (orderRequestDto.getStatus() == null || orderRequestDto.getStatus().trim().isEmpty()) {
            throw new InvalidDataException("Order status is required");
        }
        
        if (orderRequestDto.getOrderDate() == null) {
            throw new InvalidDataException("Order date is required");
        }
    }
}
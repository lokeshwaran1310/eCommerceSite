package com.example.eCommerceSite.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import com.example.eCommerceSite.repository.OrderRepo;
import com.example.eCommerceSite.repository.UserRepo;
import com.example.eCommerceSite.entity.Order;
import com.example.eCommerceSite.entity.User;
import com.example.eCommerceSite.dto.OrderRequestDto;
import com.example.eCommerceSite.dto.OrderResponseDto;
import com.example.eCommerceSite.exceptions.OrderNotFoundException;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class OrderServiceTest {

    @Mock
    private OrderRepo orderRepo;
    
    @Mock
    private UserRepo userRepo;
    
    @InjectMocks
    private OrderServiceImpl orderService;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCreateOrder() {
        OrderRequestDto requestDto = new OrderRequestDto();
        requestDto.setOrderDate(LocalDate.now());
        requestDto.setStatus("PENDING");
        requestDto.setUserId(1L);
        
        User user = new User();
        user.setId(1L);
        user.setUsername("testuser");
        
        Order savedOrder = new Order();
        savedOrder.setId(1L);
        savedOrder.setOrderDate(LocalDate.now());
        savedOrder.setStatus("PENDING");
        savedOrder.setUser(user);
        
        when(userRepo.findById(1L)).thenReturn(Optional.of(user));
        when(orderRepo.save(any(Order.class))).thenReturn(savedOrder);
        
        OrderResponseDto result = orderService.createOrder(requestDto);
        
        assertNotNull(result);
        assertEquals("PENDING", result.getStatus());
        assertEquals(1L, result.getUserId());
        verify(orderRepo, times(1)).save(any(Order.class));
    }

    @Test
    void testGetOrderById() {
        User user = new User();
        user.setId(1L);
        
        Order order = new Order();
        order.setId(1L);
        order.setOrderDate(LocalDate.now());
        order.setStatus("PENDING");
        order.setUser(user);
        
        when(orderRepo.findById(1L)).thenReturn(Optional.of(order));
        
        OrderResponseDto result = orderService.getOrderById(1L);
        
        assertNotNull(result);
        assertEquals("PENDING", result.getStatus());
        assertEquals(1L, result.getUserId());
    }

    @Test
    void testGetOrderByIdNotFound() {
        when(orderRepo.findById(1L)).thenReturn(Optional.empty());
        
        assertThrows(OrderNotFoundException.class, () -> {
            orderService.getOrderById(1L);
        });
    }

    @Test
    void testGetOrdersByUserId() {
        List<Order> orders = new ArrayList<>();
        Order order1 = new Order();
        order1.setId(1L);
        order1.setStatus("PENDING");
        orders.add(order1);
        
        when(orderRepo.findByUserId(1L)).thenReturn(orders);
        
        List<OrderResponseDto> result = orderService.getOrdersByUserId(1L);
        
        assertEquals(1, result.size());
        assertEquals("PENDING", result.get(0).getStatus());
        verify(orderRepo, times(1)).findByUserId(1L);
    }

    @Test
    void testGetOrdersByStatus() {
        List<Order> orders = new ArrayList<>();
        Order order1 = new Order();
        order1.setStatus("COMPLETED");
        orders.add(order1);
        
        when(orderRepo.findByStatus("COMPLETED")).thenReturn(orders);
        
        List<OrderResponseDto> result = orderService.getOrdersByStatus("COMPLETED");
        
        assertEquals(1, result.size());
        assertEquals("COMPLETED", result.get(0).getStatus());
        verify(orderRepo, times(1)).findByStatus("COMPLETED");
    }

    @Test
    void testDeleteOrder() {
        when(orderRepo.existsById(1L)).thenReturn(true);
        
        String result = orderService.deleteOrder(1L);
        
        assertEquals("Order deleted successfully", result);
        verify(orderRepo, times(1)).deleteById(1L);
    }
}
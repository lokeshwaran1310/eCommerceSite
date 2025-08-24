package com.example.eCommerceSite.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import com.example.eCommerceSite.repository.OrderItemRepo;
import com.example.eCommerceSite.repository.OrderRepo;
import com.example.eCommerceSite.repository.ProductRepo;
import com.example.eCommerceSite.entity.Order;
import com.example.eCommerceSite.entity.OrderItem;
import com.example.eCommerceSite.entity.Product;
import com.example.eCommerceSite.dto.OrderItemRequestDto;
import com.example.eCommerceSite.dto.OrderItemResponseDto;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class OrderItemServiceTest {

    @Mock
    private OrderItemRepo orderItemRepo;
    
    @Mock
    private OrderRepo orderRepo;
    
    @Mock
    private ProductRepo productRepo;
    
    @InjectMocks
    private OrderItemServiceImpl orderItemService;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCreateOrderItem() {
        OrderItemRequestDto requestDto = new OrderItemRequestDto();
        requestDto.setQuantity(2);
        requestDto.setProductId(1L);
        requestDto.setOrderId(1L);
        
        Order order = new Order();
        order.setId(1L);
        
        Product product = new Product();
        product.setId(1L);
        product.setName("Laptop");
        
        OrderItem savedOrderItem = new OrderItem();
        savedOrderItem.setId(1L);
        savedOrderItem.setQuantity(2);
        savedOrderItem.setOrder(order);
        savedOrderItem.setProduct(product);
        
        when(orderRepo.findById(1L)).thenReturn(Optional.of(order));
        when(productRepo.findById(1L)).thenReturn(Optional.of(product));
        when(orderItemRepo.save(any(OrderItem.class))).thenReturn(savedOrderItem);
        
        OrderItemResponseDto result = orderItemService.createOrderItem(requestDto);
        
        assertNotNull(result);
        assertEquals(2, result.getQuantity());
        assertEquals(1L, result.getOrderId());
        verify(orderItemRepo, times(1)).save(any(OrderItem.class));
    }

    @Test
    void testGetOrderItemById() {
        Order order = new Order();
        order.setId(1L);
        
        Product product = new Product();
        product.setId(1L);
        product.setName("Laptop");
        
        OrderItem orderItem = new OrderItem();
        orderItem.setId(1L);
        orderItem.setQuantity(3);
        orderItem.setOrder(order);
        orderItem.setProduct(product);
        
        when(orderItemRepo.findById(1L)).thenReturn(Optional.of(orderItem));
        
        OrderItemResponseDto result = orderItemService.getOrderItemById(1L);
        
        assertNotNull(result);
        assertEquals(3, result.getQuantity());
        assertEquals(1L, result.getOrderId());
    }

    @Test
    void testGetOrderItemsByOrderId() {
        Product product = new Product();
        product.setId(1L);
        product.setName("Test Product");
        
        List<OrderItem> orderItems = new ArrayList<>();
        OrderItem item1 = new OrderItem();
        item1.setQuantity(2);
        item1.setProduct(product);
        orderItems.add(item1);
        
        when(orderItemRepo.findByOrderId(1L)).thenReturn(orderItems);
        
        List<OrderItemResponseDto> result = orderItemService.getOrderItemsByOrderId(1L);
        
        assertEquals(1, result.size());
        assertEquals(2, result.get(0).getQuantity());
        verify(orderItemRepo, times(1)).findByOrderId(1L);
    }

    @Test
    void testGetOrderItemsByProductId() {
        Product product = new Product();
        product.setId(1L);
        product.setName("Test Product");
        
        List<OrderItem> orderItems = new ArrayList<>();
        OrderItem item1 = new OrderItem();
        item1.setQuantity(1);
        item1.setProduct(product);
        orderItems.add(item1);
        
        when(orderItemRepo.findByProductId(1L)).thenReturn(orderItems);
        
        List<OrderItemResponseDto> result = orderItemService.getOrderItemsByProductId(1L);
        
        assertEquals(1, result.size());
        assertEquals(1, result.get(0).getQuantity());
        verify(orderItemRepo, times(1)).findByProductId(1L);
    }

    @Test
    void testDeleteOrderItem() {
        when(orderItemRepo.existsById(1L)).thenReturn(true);
        
        String result = orderItemService.deleteOrderItem(1L);
        
        assertEquals("Order item deleted successfully", result);
        verify(orderItemRepo, times(1)).deleteById(1L);
    }
}
package com.example.eCommerceSite.service;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.eCommerceSite.dto.OrderItemRequestDto;
import com.example.eCommerceSite.dto.OrderItemResponseDto;
import com.example.eCommerceSite.entity.Order;
import com.example.eCommerceSite.entity.OrderItem;
import com.example.eCommerceSite.entity.Product;
import com.example.eCommerceSite.exceptions.InvalidDataException;
import com.example.eCommerceSite.exceptions.OrderItemNotFoundException;
import com.example.eCommerceSite.exceptions.OrderNotFoundException;
import com.example.eCommerceSite.exceptions.ProductNotFoundException;
import com.example.eCommerceSite.mapper.OrderItemMapper;
import com.example.eCommerceSite.repository.OrderItemRepo;
import com.example.eCommerceSite.repository.OrderRepo;
import com.example.eCommerceSite.repository.ProductRepo;

@Service
public class OrderItemServiceImpl implements OrderItemService {

    @Autowired
    private OrderItemRepo orderItemRepo;
    
    @Autowired
    private OrderRepo orderRepo;
    
    @Autowired
    private ProductRepo productRepo;

    public OrderItemResponseDto createOrderItem(OrderItemRequestDto orderItemRequestDto) {
        validateOrderItemRequest(orderItemRequestDto);
        
        Order order = orderRepo.findById(orderItemRequestDto.getOrderId())
                .orElseThrow(() -> new OrderNotFoundException(orderItemRequestDto.getOrderId()));
        Product product = productRepo.findById(orderItemRequestDto.getProductId())
                .orElseThrow(() -> new ProductNotFoundException(orderItemRequestDto.getProductId()));
        
        OrderItem orderItem = OrderItemMapper.toEntity(orderItemRequestDto);
        orderItem.setOrder(order);
        orderItem.setProduct(product);
        orderItemRepo.save(orderItem);
        return OrderItemMapper.toResponseDto(orderItem);
    }

    public OrderItemResponseDto getOrderItemById(Long id) {
        if (id == null || id <= 0) {
            throw new InvalidDataException("Invalid order item ID: " + id);
        }
        
        OrderItem orderItem = orderItemRepo.findById(id)
                .orElseThrow(() -> new OrderItemNotFoundException(id));
        return OrderItemMapper.toResponseDto(orderItem);
    }

    public OrderItemResponseDto updateOrderItem(Long id, OrderItemRequestDto orderItemRequestDto) {
        if (id == null || id <= 0) {
            throw new InvalidDataException("Invalid order item ID: " + id);
        }
        
        validateOrderItemRequest(orderItemRequestDto);
        
        OrderItem orderItem = orderItemRepo.findById(id)
                .orElseThrow(() -> new InvalidDataException("Order item not found with id: " + id));
        
        OrderItemMapper.updateEntity(orderItem, orderItemRequestDto);
        orderItemRepo.save(orderItem);
        return OrderItemMapper.toResponseDto(orderItem);
    }

    public String deleteOrderItem(Long id) {
        if (id == null || id <= 0) {
            throw new InvalidDataException("Invalid order item ID: " + id);
        }
        
        if (!orderItemRepo.existsById(id)) {
            throw new InvalidDataException("Order item not found with id: " + id);
        }
        
        orderItemRepo.deleteById(id);
        return "Order item deleted successfully";
    }

    public List<OrderItemResponseDto> getOrderItemsByOrderId(Long orderId) {
        List<OrderItem> orderItems = orderItemRepo.findByOrderId(orderId);
        return orderItems.stream()
                .map(OrderItemMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    public List<OrderItemResponseDto> getOrderItemsByProductId(Long productId) {
        List<OrderItem> orderItems = orderItemRepo.findByProductId(productId);
        return orderItems.stream()
                .map(OrderItemMapper::toResponseDto)
                .collect(Collectors.toList());
    }
    
    private void validateOrderItemRequest(OrderItemRequestDto orderItemRequestDto) {
        if (orderItemRequestDto == null) {
            throw new InvalidDataException("Order item request cannot be null");
        }
        
        if (orderItemRequestDto.getQuantity() <= 0) {
            throw new InvalidDataException("Quantity must be greater than 0");
        }
        
        if (orderItemRequestDto.getProductId() == null || orderItemRequestDto.getProductId() <= 0) {
            throw new InvalidDataException("Valid product ID is required");
        }
        
        if (orderItemRequestDto.getOrderId() == null || orderItemRequestDto.getOrderId() <= 0) {
            throw new InvalidDataException("Valid order ID is required");
        }
    }
}
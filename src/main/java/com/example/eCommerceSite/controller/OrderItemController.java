package com.example.eCommerceSite.controller;

import java.util.List;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.example.eCommerceSite.dto.OrderItemRequestDto;
import com.example.eCommerceSite.dto.OrderItemResponseDto;
import com.example.eCommerceSite.service.OrderItemService;

@RestController
@RequestMapping("/api/order-items")
@Tag(name = "Order Item Management", description = "APIs for managing order items")
public class OrderItemController {

    @Autowired
    private OrderItemService orderItemService;

    @PostMapping
    @Operation(summary = "Create order item", description = "Add an item to an order", security = @SecurityRequirement(name = "Bearer Authentication"))
    public ResponseEntity<OrderItemResponseDto> createOrderItem(@Valid @RequestBody OrderItemRequestDto orderItemRequestDto) {
        OrderItemResponseDto response = orderItemService.createOrderItem(orderItemRequestDto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get order item by ID", description = "Retrieve order item details by ID", security = @SecurityRequirement(name = "Bearer Authentication"))
    public ResponseEntity<OrderItemResponseDto> getOrderItemById(@PathVariable Long id) {
        OrderItemResponseDto response = orderItemService.getOrderItemById(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update order item", description = "Update order item information", security = @SecurityRequirement(name = "Bearer Authentication"))
    public ResponseEntity<OrderItemResponseDto> updateOrderItem(@PathVariable Long id, @Valid @RequestBody OrderItemRequestDto orderItemRequestDto) {
        OrderItemResponseDto response = orderItemService.updateOrderItem(id, orderItemRequestDto);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete order item", description = "Remove an item from an order", security = @SecurityRequirement(name = "Bearer Authentication"))
    public ResponseEntity<String> deleteOrderItem(@PathVariable Long id) {
        String response = orderItemService.deleteOrderItem(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/order/{orderId}")
    @Operation(summary = "Get order items by order", description = "Retrieve all items for a specific order", security = @SecurityRequirement(name = "Bearer Authentication"))
    public ResponseEntity<List<OrderItemResponseDto>> getOrderItemsByOrderId(@PathVariable Long orderId) {
        List<OrderItemResponseDto> response = orderItemService.getOrderItemsByOrderId(orderId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/product/{productId}")
    @Operation(summary = "Get order items by product", description = "Retrieve all order items for a specific product", security = @SecurityRequirement(name = "Bearer Authentication"))
    public ResponseEntity<List<OrderItemResponseDto>> getOrderItemsByProductId(@PathVariable Long productId) {
        List<OrderItemResponseDto> response = orderItemService.getOrderItemsByProductId(productId);
        return ResponseEntity.ok(response);
    }
}
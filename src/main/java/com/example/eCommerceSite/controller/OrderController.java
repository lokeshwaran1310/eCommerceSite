package com.example.eCommerceSite.controller;

import java.time.LocalDate;
import java.util.List;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.example.eCommerceSite.dto.OrderRequestDto;
import com.example.eCommerceSite.dto.OrderResponseDto;
import com.example.eCommerceSite.service.OrderService;

@RestController
@RequestMapping("/api/orders")
@Tag(name = "Order Management", description = "APIs for managing orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping
    @Operation(summary = "Create order", description = "Place a new order", security = @SecurityRequirement(name = "Bearer Authentication"))
    public ResponseEntity<OrderResponseDto> createOrder(@Valid @RequestBody OrderRequestDto orderRequestDto) {
        OrderResponseDto response = orderService.createOrder(orderRequestDto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get order by ID", description = "Retrieve order details by ID", security = @SecurityRequirement(name = "Bearer Authentication"))
    public ResponseEntity<OrderResponseDto> getOrderById(@PathVariable Long id) {
        OrderResponseDto response = orderService.getOrderById(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update order", description = "Update order information (ADMIN/MANAGER only)", security = @SecurityRequirement(name = "Bearer Authentication"))
    public ResponseEntity<OrderResponseDto> updateOrder(@PathVariable Long id, @Valid @RequestBody OrderRequestDto orderRequestDto) {
        OrderResponseDto response = orderService.updateOrder(id, orderRequestDto);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete order", description = "Delete order (ADMIN only)", security = @SecurityRequirement(name = "Bearer Authentication"))
    public ResponseEntity<String> deleteOrder(@PathVariable Long id) {
        String response = orderService.deleteOrder(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/page")
    @Operation(summary = "Get orders with pagination", description = "Retrieve orders with pagination and sorting", security = @SecurityRequirement(name = "Bearer Authentication"))
    public ResponseEntity<Page<OrderResponseDto>> getAllOrdersByPage(Pageable pageable) {
        Page<OrderResponseDto> response = orderService.getAllOrdersByPage(pageable);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "Get orders by user", description = "Retrieve all orders for a specific user", security = @SecurityRequirement(name = "Bearer Authentication"))
    public ResponseEntity<List<OrderResponseDto>> getOrdersByUserId(@PathVariable Long userId) {
        List<OrderResponseDto> response = orderService.getOrdersByUserId(userId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "Get orders by status", description = "Retrieve orders filtered by status", security = @SecurityRequirement(name = "Bearer Authentication"))
    public ResponseEntity<List<OrderResponseDto>> getOrdersByStatus(@PathVariable String status) {
        List<OrderResponseDto> response = orderService.getOrdersByStatus(status);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/date-range")
    @Operation(summary = "Get orders by date range", description = "Retrieve orders within a specific date range", security = @SecurityRequirement(name = "Bearer Authentication"))
    public ResponseEntity<List<OrderResponseDto>> getOrdersByDateRange(
            @RequestParam LocalDate startDate, 
            @RequestParam LocalDate endDate) {
        List<OrderResponseDto> response = orderService.getOrdersByDateRange(startDate, endDate);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/user/{userId}/date-range")
    @Operation(summary = "Get user orders by date range", description = "Retrieve orders for a specific user within a date range", security = @SecurityRequirement(name = "Bearer Authentication"))
    public ResponseEntity<List<OrderResponseDto>> getOrdersForUserInDateRange(
            @PathVariable Long userId,
            @RequestParam LocalDate startDate, 
            @RequestParam LocalDate endDate) {
        List<OrderResponseDto> response = orderService.getOrdersForUserInDateRange(userId, startDate, endDate);
        return ResponseEntity.ok(response);
    }
}
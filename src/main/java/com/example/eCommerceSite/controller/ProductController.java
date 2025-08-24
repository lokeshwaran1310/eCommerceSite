package com.example.eCommerceSite.controller;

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
import com.example.eCommerceSite.dto.ProductRequestDto;
import com.example.eCommerceSite.dto.ProductResponseDto;
import com.example.eCommerceSite.service.ProductService;

@RestController
@RequestMapping("/api/products")
@Tag(name = "Product Management", description = "APIs for managing products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping
    @Operation(summary = "Create product", description = "Create a new product (ADMIN/MANAGER only)", security = @SecurityRequirement(name = "Bearer Authentication"))
    public ResponseEntity<ProductResponseDto> createProduct(@Valid @RequestBody ProductRequestDto productRequestDto) {
        ProductResponseDto response = productService.createProduct(productRequestDto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get product by ID", description = "Retrieve product details by ID", security = @SecurityRequirement(name = "Bearer Authentication"))
    public ResponseEntity<ProductResponseDto> getProductById(@PathVariable Long id) {
        ProductResponseDto response = productService.getProductById(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update product", description = "Update product information (ADMIN/MANAGER only)", security = @SecurityRequirement(name = "Bearer Authentication"))
    public ResponseEntity<ProductResponseDto> updateProduct(@PathVariable Long id, @Valid @RequestBody ProductRequestDto productRequestDto) {
        ProductResponseDto response = productService.updateProduct(id, productRequestDto);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete product", description = "Delete product (ADMIN/MANAGER only)", security = @SecurityRequirement(name = "Bearer Authentication"))
    public ResponseEntity<String> deleteProduct(@PathVariable Long id) {
        String response = productService.deleteProduct(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    @Operation(summary = "Get all products", description = "Retrieve all products", security = @SecurityRequirement(name = "Bearer Authentication"))
    public ResponseEntity<List<ProductResponseDto>> getAllProducts() {
        List<ProductResponseDto> response = productService.getAllProducts();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/page")
    @Operation(summary = "Get products with pagination", description = "Retrieve products with pagination and sorting", security = @SecurityRequirement(name = "Bearer Authentication"))
    public ResponseEntity<Page<ProductResponseDto>> getProductsByPage(Pageable pageable) {
        Page<ProductResponseDto> response = productService.getProductsByPage(pageable);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/category/{category}")
    @Operation(summary = "Get products by category", description = "Retrieve products filtered by category", security = @SecurityRequirement(name = "Bearer Authentication"))
    public ResponseEntity<List<ProductResponseDto>> getProductsByCategory(@PathVariable String category) {
        List<ProductResponseDto> response = productService.getProductsByCategory(category);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/search/{name}")
    @Operation(summary = "Search products by name", description = "Search products by name substring", security = @SecurityRequirement(name = "Bearer Authentication"))
    public ResponseEntity<List<ProductResponseDto>> searchProductsByName(@PathVariable String name) {
        List<ProductResponseDto> response = productService.searchProductsByName(name);
        return ResponseEntity.ok(response);
    }
}
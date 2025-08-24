package com.example.eCommerceSite.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.example.eCommerceSite.dto.ProductResponseDto;
import com.example.eCommerceSite.service.ProductFilterService;

@RestController
@RequestMapping("/api/products/filter")
@Tag(name = "Product Filtering", description = "APIs for filtering products using Java Streams")
public class ProductFilterController {

    @Autowired
    private ProductFilterService productFilterService;

    @GetMapping("/category/{category}")
    @Operation(summary = "Filter by category", description = "Filter products by category using Java Streams", security = @SecurityRequirement(name = "Bearer Authentication"))
    public ResponseEntity<List<ProductResponseDto>> filterByCategory(@PathVariable String category) {
        List<ProductResponseDto> products = productFilterService.filterByCategory(category);
        return ResponseEntity.ok(products);
    }

    @GetMapping("/price-range")
    @Operation(summary = "Filter by price range", description = "Filter products by price range using Java Streams", security = @SecurityRequirement(name = "Bearer Authentication"))
    public ResponseEntity<List<ProductResponseDto>> filterByPriceRange(
            @RequestParam Double minPrice, 
            @RequestParam Double maxPrice) {
        List<ProductResponseDto> products = productFilterService.filterByPriceRange(minPrice, maxPrice);
        return ResponseEntity.ok(products);
    }

    @GetMapping("/name/{nameSubstring}")
    @Operation(summary = "Filter by name", description = "Filter products by name substring using Java Streams", security = @SecurityRequirement(name = "Bearer Authentication"))
    public ResponseEntity<List<ProductResponseDto>> filterByNameSubstring(@PathVariable String nameSubstring) {
        List<ProductResponseDto> products = productFilterService.filterByNameSubstring(nameSubstring);
        return ResponseEntity.ok(products);
    }

    @GetMapping("/advanced")
    @Operation(summary = "Advanced filtering", description = "Filter products by multiple criteria using Java Streams", security = @SecurityRequirement(name = "Bearer Authentication"))
    public ResponseEntity<List<ProductResponseDto>> advancedFilter(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(required = false) String nameSubstring) {
        List<ProductResponseDto> products = productFilterService.advancedFilter(category, minPrice, maxPrice, nameSubstring);
        return ResponseEntity.ok(products);
    }
}
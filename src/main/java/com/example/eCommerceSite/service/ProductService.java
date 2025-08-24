package com.example.eCommerceSite.service;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.example.eCommerceSite.dto.ProductRequestDto;
import com.example.eCommerceSite.dto.ProductResponseDto;

public interface ProductService {
    ProductResponseDto createProduct(ProductRequestDto productRequestDto);
    ProductResponseDto getProductById(Long id);
    ProductResponseDto updateProduct(Long id, ProductRequestDto productRequestDto);
    String deleteProduct(Long id);
    List<ProductResponseDto> getAllProducts();
    Page<ProductResponseDto> getProductsByPage(Pageable pageable);
    List<ProductResponseDto> getProductsByCategory(String category);
    List<ProductResponseDto> searchProductsByName(String name);
}
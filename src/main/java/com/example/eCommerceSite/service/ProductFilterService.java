package com.example.eCommerceSite.service;

import java.util.List;
import com.example.eCommerceSite.dto.ProductResponseDto;

public interface ProductFilterService {
    List<ProductResponseDto> filterByCategory(String category);
    List<ProductResponseDto> filterByPriceRange(Double minPrice, Double maxPrice);
    List<ProductResponseDto> filterByNameSubstring(String nameSubstring);
    List<ProductResponseDto> advancedFilter(String category, Double minPrice, Double maxPrice, String nameSubstring);
}
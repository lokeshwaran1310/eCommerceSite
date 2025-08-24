package com.example.eCommerceSite.service;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.eCommerceSite.dto.ProductResponseDto;
import com.example.eCommerceSite.entity.Product;
import com.example.eCommerceSite.mapper.ProductMapper;
import com.example.eCommerceSite.repository.ProductRepo;

@Service
public class ProductFilterServiceImpl implements ProductFilterService {

    @Autowired
    private ProductRepo productRepo;

    @Override
    public List<ProductResponseDto> filterByCategory(String category) {
        return productRepo.findAll().stream()
                .filter(product -> product.getCategory().equalsIgnoreCase(category))
                .map(ProductMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductResponseDto> filterByPriceRange(Double minPrice, Double maxPrice) {
        return productRepo.findAll().stream()
                .filter(product -> product.getPrice() >= minPrice && product.getPrice() <= maxPrice)
                .map(ProductMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductResponseDto> filterByNameSubstring(String nameSubstring) {
        return productRepo.findAll().stream()
                .filter(product -> product.getName().toLowerCase().contains(nameSubstring.toLowerCase()))
                .map(ProductMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductResponseDto> advancedFilter(String category, Double minPrice, Double maxPrice, String nameSubstring) {
        return productRepo.findAll().stream()
                .filter(product -> category == null || product.getCategory().equalsIgnoreCase(category))
                .filter(product -> minPrice == null || product.getPrice() >= minPrice)
                .filter(product -> maxPrice == null || product.getPrice() <= maxPrice)
                .filter(product -> nameSubstring == null || product.getName().toLowerCase().contains(nameSubstring.toLowerCase()))
                .map(ProductMapper::toResponseDto)
                .collect(Collectors.toList());
    }
}
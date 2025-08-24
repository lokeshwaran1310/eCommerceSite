package com.example.eCommerceSite.service;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.example.eCommerceSite.dto.ProductRequestDto;
import com.example.eCommerceSite.dto.ProductResponseDto;
import com.example.eCommerceSite.entity.Product;
import com.example.eCommerceSite.exceptions.InvalidDataException;
import com.example.eCommerceSite.exceptions.ProductNotFoundException;
import com.example.eCommerceSite.mapper.ProductMapper;
import com.example.eCommerceSite.repository.ProductRepo;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepo productRepo;

    public ProductResponseDto createProduct(ProductRequestDto productRequestDto) {
        validateProductRequest(productRequestDto);
        
        Product product = ProductMapper.toEntity(productRequestDto);
        productRepo.save(product);
        return ProductMapper.toResponseDto(product);
    }

    public ProductResponseDto getProductById(Long id) {
        if (id == null || id <= 0) {
            throw new InvalidDataException("Invalid product ID: " + id);
        }
        
        Product product = productRepo.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
        return ProductMapper.toResponseDto(product);
    }

    public ProductResponseDto updateProduct(Long id, ProductRequestDto productRequestDto) {
        if (id == null || id <= 0) {
            throw new InvalidDataException("Invalid product ID: " + id);
        }
        
        validateProductRequest(productRequestDto);
        
        Product product = productRepo.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
        
        ProductMapper.updateEntity(product, productRequestDto);
        productRepo.save(product);
        return ProductMapper.toResponseDto(product);
    }

    public String deleteProduct(Long id) {
        if (id == null || id <= 0) {
            throw new InvalidDataException("Invalid product ID: " + id);
        }
        
        if (!productRepo.existsById(id)) {
            throw new ProductNotFoundException(id);
        }
        
        productRepo.deleteById(id);
        return "Product deleted successfully";
    }

    public List<ProductResponseDto> getAllProducts() {
        return productRepo.findAll().stream()
                .map(ProductMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    public Page<ProductResponseDto> getProductsByPage(Pageable pageable) {
        Page<Product> productPage = productRepo.findAll(pageable);
        return productPage.map(ProductMapper::toResponseDto);
    }

    public List<ProductResponseDto> getProductsByCategory(String category) {
        List<Product> products = productRepo.findByCategory(category);
        return products.stream()
                .map(ProductMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    public List<ProductResponseDto> searchProductsByName(String name) {
        List<Product> products = productRepo.findByNameContaining(name);
        return products.stream()
                .map(ProductMapper::toResponseDto)
                .collect(Collectors.toList());
    }
    
    private void validateProductRequest(ProductRequestDto productRequestDto) {
        if (productRequestDto == null) {
            throw new InvalidDataException("Product request cannot be null");
        }
        
        if (productRequestDto.getName() == null || productRequestDto.getName().trim().isEmpty()) {
            throw new InvalidDataException("Product name is required");
        }
        
        if (productRequestDto.getPrice() <= 0) {
            throw new InvalidDataException("Product price must be greater than 0");
        }
        
        if (productRequestDto.getCategory() == null || productRequestDto.getCategory().trim().isEmpty()) {
            throw new InvalidDataException("Product category is required");
        }
    }
}
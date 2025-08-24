package com.example.eCommerceSite.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import com.example.eCommerceSite.repository.ProductRepo;
import com.example.eCommerceSite.entity.Product;
import com.example.eCommerceSite.dto.ProductRequestDto;
import com.example.eCommerceSite.dto.ProductResponseDto;
import com.example.eCommerceSite.exceptions.ProductNotFoundException;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class ProductServiceTest {

    @Mock
    private ProductRepo productRepo;
    
    @InjectMocks
    private ProductServiceImpl productService;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllProducts() {
        List<Product> products = new ArrayList<>();
        Product product1 = new Product();
        product1.setId(1L);
        product1.setName("Laptop");
        product1.setPrice(999.99);
        product1.setCategory("Electronics");
        
        Product product2 = new Product();
        product2.setId(2L);
        product2.setName("Phone");
        product2.setPrice(599.99);
        product2.setCategory("Electronics");
        
        products.add(product1);
        products.add(product2);
        
        when(productRepo.findAll()).thenReturn(products);
        
        List<ProductResponseDto> result = productService.getAllProducts();
        
        assertEquals(2, result.size());
        assertEquals("Laptop", result.get(0).getName());
        assertEquals("Phone", result.get(1).getName());
    }

    @Test
    void testCreateProduct() {
        ProductRequestDto requestDto = new ProductRequestDto();
        requestDto.setName("Tablet");
        requestDto.setDescription("10-inch tablet");
        requestDto.setPrice(299.99);
        requestDto.setCategory("Electronics");
        
        Product savedProduct = new Product();
        savedProduct.setId(1L);
        savedProduct.setName("Tablet");
        savedProduct.setDescription("10-inch tablet");
        savedProduct.setPrice(299.99);
        savedProduct.setCategory("Electronics");
        
        when(productRepo.save(any(Product.class))).thenReturn(savedProduct);
        
        ProductResponseDto result = productService.createProduct(requestDto);
        
        assertNotNull(result);
        assertEquals("Tablet", result.getName());
        assertEquals(299.99, result.getPrice());
        verify(productRepo, times(1)).save(any(Product.class));
    }

    @Test
    void testGetProductById() {
        Product product = new Product();
        product.setId(1L);
        product.setName("Laptop");
        product.setPrice(999.99);
        product.setCategory("Electronics");
        
        when(productRepo.findById(1L)).thenReturn(Optional.of(product));
        
        ProductResponseDto result = productService.getProductById(1L);
        
        assertNotNull(result);
        assertEquals("Laptop", result.getName());
        assertEquals(999.99, result.getPrice());
    }

    @Test
    void testGetProductByIdNotFound() {
        when(productRepo.findById(1L)).thenReturn(Optional.empty());
        
        assertThrows(ProductNotFoundException.class, () -> {
            productService.getProductById(1L);
        });
    }

    @Test
    void testGetProductsByCategory() {
        List<Product> products = new ArrayList<>();
        Product product1 = new Product();
        product1.setName("Laptop");
        product1.setCategory("Electronics");
        products.add(product1);
        
        when(productRepo.findByCategory("Electronics")).thenReturn(products);
        
        List<ProductResponseDto> result = productService.getProductsByCategory("Electronics");
        
        assertEquals(1, result.size());
        assertEquals("Laptop", result.get(0).getName());
        verify(productRepo, times(1)).findByCategory("Electronics");
    }

    @Test
    void testDeleteProduct() {
        when(productRepo.existsById(1L)).thenReturn(true);
        
        String result = productService.deleteProduct(1L);
        
        assertEquals("Product deleted successfully", result);
        verify(productRepo, times(1)).deleteById(1L);
    }
}
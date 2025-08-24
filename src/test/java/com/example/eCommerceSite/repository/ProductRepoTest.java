package com.example.eCommerceSite.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import com.example.eCommerceSite.entity.Product;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
public class ProductRepoTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private ProductRepo productRepo;

    @Test
    void testFindByCategory() {
        Product product1 = new Product();
        product1.setName("Laptop");
        product1.setDescription("Gaming laptop");
        product1.setPrice(999.99);
        product1.setCategory("Electronics");
        
        Product product2 = new Product();
        product2.setName("T-Shirt");
        product2.setDescription("Cotton t-shirt");
        product2.setPrice(19.99);
        product2.setCategory("Clothing");
        
        entityManager.persistAndFlush(product1);
        entityManager.persistAndFlush(product2);
        
        List<Product> electronics = productRepo.findByCategory("Electronics");
        
        assertEquals(1, electronics.size());
        assertEquals("Laptop", electronics.get(0).getName());
    }

    @Test
    void testFindByNameContaining() {
        Product product1 = new Product();
        product1.setName("Gaming Laptop");
        product1.setDescription("High-end gaming laptop");
        product1.setPrice(1299.99);
        product1.setCategory("Electronics");
        
        Product product2 = new Product();
        product2.setName("Office Laptop");
        product2.setDescription("Business laptop");
        product2.setPrice(799.99);
        product2.setCategory("Electronics");
        
        entityManager.persistAndFlush(product1);
        entityManager.persistAndFlush(product2);
        
        List<Product> laptops = productRepo.findByNameContaining("Laptop");
        
        assertEquals(2, laptops.size());
        assertTrue(laptops.stream().anyMatch(p -> p.getName().equals("Gaming Laptop")));
        assertTrue(laptops.stream().anyMatch(p -> p.getName().equals("Office Laptop")));
    }

    @Test
    void testFindByCategoryEmpty() {
        List<Product> products = productRepo.findByCategory("NonExistent");
        assertTrue(products.isEmpty());
    }
}
package com.example.eCommerceSite.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import com.example.eCommerceSite.entity.Order;
import com.example.eCommerceSite.entity.OrderItem;
import com.example.eCommerceSite.entity.Product;
import com.example.eCommerceSite.entity.User;
import java.time.LocalDate;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
public class OrderItemRepoTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private OrderItemRepo orderItemRepo;

    @Test
    void testFindByOrderId() {
        User user = new User();
        user.setUsername("testuser");
        user.setEmail("test@test.com");
        user.setPassword("password");
        user.setRole("CUSTOMER");
        entityManager.persistAndFlush(user);

        Order order = new Order();
        order.setOrderDate(LocalDate.now());
        order.setStatus("PENDING");
        order.setUser(user);
        entityManager.persistAndFlush(order);

        Product product = new Product();
        product.setName("Laptop");
        product.setDescription("Gaming laptop");
        product.setPrice(999.99);
        product.setCategory("Electronics");
        entityManager.persistAndFlush(product);

        OrderItem item1 = new OrderItem();
        item1.setQuantity(2);
        item1.setOrder(order);
        item1.setProduct(product);
        
        OrderItem item2 = new OrderItem();
        item2.setQuantity(1);
        item2.setOrder(order);
        item2.setProduct(product);
        
        entityManager.persistAndFlush(item1);
        entityManager.persistAndFlush(item2);
        
        List<OrderItem> orderItems = orderItemRepo.findByOrderId(order.getId());
        
        assertEquals(2, orderItems.size());
        assertTrue(orderItems.stream().anyMatch(i -> i.getQuantity() == 2));
        assertTrue(orderItems.stream().anyMatch(i -> i.getQuantity() == 1));
    }

    @Test
    void testFindByProductId() {
        User user = new User();
        user.setUsername("testuser");
        user.setEmail("test@test.com");
        user.setPassword("password");
        user.setRole("CUSTOMER");
        entityManager.persistAndFlush(user);

        Order order = new Order();
        order.setOrderDate(LocalDate.now());
        order.setStatus("PENDING");
        order.setUser(user);
        entityManager.persistAndFlush(order);

        Product product = new Product();
        product.setName("Laptop");
        product.setDescription("Gaming laptop");
        product.setPrice(999.99);
        product.setCategory("Electronics");
        entityManager.persistAndFlush(product);

        OrderItem item1 = new OrderItem();
        item1.setQuantity(3);
        item1.setOrder(order);
        item1.setProduct(product);
        
        entityManager.persistAndFlush(item1);
        
        List<OrderItem> orderItems = orderItemRepo.findByProductId(product.getId());
        
        assertEquals(1, orderItems.size());
        assertEquals(3, orderItems.get(0).getQuantity());
        assertEquals(product.getId(), orderItems.get(0).getProduct().getId());
    }

    @Test
    void testFindByOrder() {
        User user = new User();
        user.setUsername("testuser");
        user.setEmail("test@test.com");
        user.setPassword("password");
        user.setRole("CUSTOMER");
        entityManager.persistAndFlush(user);

        Order order = new Order();
        order.setOrderDate(LocalDate.now());
        order.setStatus("PENDING");
        order.setUser(user);
        entityManager.persistAndFlush(order);

        Product product = new Product();
        product.setName("Phone");
        product.setDescription("Smartphone");
        product.setPrice(599.99);
        product.setCategory("Electronics");
        entityManager.persistAndFlush(product);

        OrderItem item = new OrderItem();
        item.setQuantity(1);
        item.setOrder(order);
        item.setProduct(product);
        entityManager.persistAndFlush(item);
        
        List<OrderItem> orderItems = orderItemRepo.findByOrder(order);
        
        assertEquals(1, orderItems.size());
        assertEquals(1, orderItems.get(0).getQuantity());
    }
}
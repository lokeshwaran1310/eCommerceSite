package com.example.eCommerceSite.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import com.example.eCommerceSite.entity.Order;
import com.example.eCommerceSite.entity.User;
import java.time.LocalDate;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
public class OrderRepoTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private OrderRepo orderRepo;

    @Test
    void testFindByUserId() {
        User user = new User();
        user.setUsername("testuser");
        user.setEmail("test@test.com");
        user.setPassword("password");
        user.setRole("CUSTOMER");
        entityManager.persistAndFlush(user);

        Order order1 = new Order();
        order1.setOrderDate(LocalDate.now());
        order1.setStatus("PENDING");
        order1.setUser(user);
        
        Order order2 = new Order();
        order2.setOrderDate(LocalDate.now());
        order2.setStatus("COMPLETED");
        order2.setUser(user);
        
        entityManager.persistAndFlush(order1);
        entityManager.persistAndFlush(order2);
        
        List<Order> orders = orderRepo.findByUserId(user.getId());
        
        assertEquals(2, orders.size());
        assertTrue(orders.stream().anyMatch(o -> o.getStatus().equals("PENDING")));
        assertTrue(orders.stream().anyMatch(o -> o.getStatus().equals("COMPLETED")));
    }

    @Test
    void testFindByStatus() {
        User user = new User();
        user.setUsername("testuser");
        user.setEmail("test@test.com");
        user.setPassword("password");
        user.setRole("CUSTOMER");
        entityManager.persistAndFlush(user);

        Order order1 = new Order();
        order1.setOrderDate(LocalDate.now());
        order1.setStatus("PENDING");
        order1.setUser(user);
        
        Order order2 = new Order();
        order2.setOrderDate(LocalDate.now());
        order2.setStatus("COMPLETED");
        order2.setUser(user);
        
        entityManager.persistAndFlush(order1);
        entityManager.persistAndFlush(order2);
        
        List<Order> pendingOrders = orderRepo.findByStatus("PENDING");
        
        assertEquals(1, pendingOrders.size());
        assertEquals("PENDING", pendingOrders.get(0).getStatus());
    }

    @Test
    void testFindByOrderDateBetween() {
        User user = new User();
        user.setUsername("testuser");
        user.setEmail("test@test.com");
        user.setPassword("password");
        user.setRole("CUSTOMER");
        entityManager.persistAndFlush(user);

        Order order1 = new Order();
        order1.setOrderDate(LocalDate.of(2024, 1, 15));
        order1.setStatus("PENDING");
        order1.setUser(user);
        
        Order order2 = new Order();
        order2.setOrderDate(LocalDate.of(2024, 2, 15));
        order2.setStatus("COMPLETED");
        order2.setUser(user);
        
        entityManager.persistAndFlush(order1);
        entityManager.persistAndFlush(order2);
        
        List<Order> orders = orderRepo.findByOrderDateBetween(
            LocalDate.of(2024, 1, 1), 
            LocalDate.of(2024, 1, 31)
        );
        
        assertEquals(1, orders.size());
        assertEquals(LocalDate.of(2024, 1, 15), orders.get(0).getOrderDate());
    }
}
package com.example.eCommerceSite.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.eCommerceSite.entity.Order;
import com.example.eCommerceSite.entity.OrderItem;
import com.example.eCommerceSite.entity.Product;

public interface OrderItemRepo extends JpaRepository<OrderItem, Long> {
    List<OrderItem> findByOrder(Order order);
    List<OrderItem> findByOrderId(Long orderId);
    List<OrderItem> findByProduct(Product product);
    List<OrderItem> findByProductId(Long productId);
}
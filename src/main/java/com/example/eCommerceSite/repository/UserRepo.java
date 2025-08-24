package com.example.eCommerceSite.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import com.example.eCommerceSite.entity.User;

public interface UserRepo extends JpaRepository<User, Long> {
    User findByUsername(String username);
    List<User> findByRole(String role);
}

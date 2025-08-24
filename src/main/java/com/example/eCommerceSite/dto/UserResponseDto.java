package com.example.eCommerceSite.dto;

import java.util.List;

public class UserResponseDto {
    private Long id;
    private String username;
    private String email;
    private String role;
    private List<OrderResponseDto> orders;

    public UserResponseDto() {}

    public UserResponseDto(Long id, String username, String email, String role, List<OrderResponseDto> orders) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.role = role;
        this.orders = orders;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public List<OrderResponseDto> getOrders() {
        return orders;
    }

    public void setOrders(List<OrderResponseDto> orders) {
        this.orders = orders;
    }
}
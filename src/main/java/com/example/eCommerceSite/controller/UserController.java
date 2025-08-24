package com.example.eCommerceSite.controller;

import java.util.List;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.example.eCommerceSite.dto.UserRequestDto;
import com.example.eCommerceSite.dto.UserResponseDto;
import com.example.eCommerceSite.service.UserService;

@RestController
@RequestMapping("/api/users")
@Tag(name = "User Management", description = "APIs for managing users (ADMIN only)")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping
    @Operation(summary = "Create new user", description = "Create a new user account (ADMIN only)", security = @SecurityRequirement(name = "Bearer Authentication"))
    public ResponseEntity<UserResponseDto> createUser(@Valid @RequestBody UserRequestDto userRequestDto) {
        UserResponseDto response = userService.createUser(userRequestDto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get user by ID", description = "Retrieve user details by ID (ADMIN only)", security = @SecurityRequirement(name = "Bearer Authentication"))
    public ResponseEntity<UserResponseDto> getUserById(@PathVariable Long id) {
        UserResponseDto response = userService.getUserById(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update user", description = "Update user information (ADMIN only)", security = @SecurityRequirement(name = "Bearer Authentication"))
    public ResponseEntity<UserResponseDto> updateUser(@PathVariable Long id, @Valid @RequestBody UserRequestDto userRequestDto) {
        UserResponseDto response = userService.updateUser(id, userRequestDto);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete user", description = "Delete user account (ADMIN only)", security = @SecurityRequirement(name = "Bearer Authentication"))
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        String response = userService.deleteUser(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    @Operation(summary = "Get all users", description = "Retrieve all users (ADMIN only)", security = @SecurityRequirement(name = "Bearer Authentication"))
    public ResponseEntity<List<UserResponseDto>> getAllUsers() {
        List<UserResponseDto> response = userService.getAllUsers();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/page")
    @Operation(summary = "Get users with pagination", description = "Retrieve users with pagination and sorting (ADMIN only)", security = @SecurityRequirement(name = "Bearer Authentication"))
    public ResponseEntity<Page<UserResponseDto>> getUsersByPage(Pageable pageable) {
        Page<UserResponseDto> response = userService.getUsersByPage(pageable);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/username/{username}")
    @Operation(summary = "Get user by username", description = "Retrieve user by username (ADMIN only)", security = @SecurityRequirement(name = "Bearer Authentication"))
    public ResponseEntity<UserResponseDto> getUserByUsername(@PathVariable String username) {
        UserResponseDto response = userService.getUserByUsername(username);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/role/{role}")
    @Operation(summary = "Get users by role", description = "Retrieve users by role (ADMIN only)", security = @SecurityRequirement(name = "Bearer Authentication"))
    public ResponseEntity<List<UserResponseDto>> getUsersByRole(@PathVariable String role) {
        List<UserResponseDto> response = userService.getUsersByRole(role);
        return ResponseEntity.ok(response);
    }
}
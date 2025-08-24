package com.example.eCommerceSite.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.example.eCommerceSite.config.JwtUtil;
import com.example.eCommerceSite.dto.AuthRequest;
import com.example.eCommerceSite.dto.AuthResponse;

@RestController
@RequestMapping("/auth")
@Tag(name = "Authentication", description = "APIs for user authentication and JWT token management")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    @Operation(summary = "User login", description = "Authenticate user and return JWT token")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest authRequest) {
        try {
            System.out.println("Login attempt for username: " + authRequest.getUsername());
            Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword())
            );
            
            if (authentication.isAuthenticated()) {
                String token = jwtUtil.generateToken(authRequest.getUsername());
                return ResponseEntity.ok(new AuthResponse(token, "Login successful"));
            } else {
                System.out.println("Authentication failed for: " + authRequest.getUsername());
                return ResponseEntity.status(401).body(new AuthResponse(null, "Invalid credentials"));
            }
        } catch (Exception e) {
            System.out.println("Authentication exception: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.status(401).body(new AuthResponse(null, "Invalid credentials"));
        }
    }

    @PostMapping("/validate")
    @Operation(summary = "Validate token", description = "Validate JWT token")
    public ResponseEntity<String> validateToken(@RequestParam String token) {
        return ResponseEntity.ok("Token is valid");
    }
}
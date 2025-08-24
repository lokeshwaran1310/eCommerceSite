package com.example.eCommerceSite.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.eCommerceSite.entity.User;
import com.example.eCommerceSite.repository.UserRepo;

@RestController
public class TestController {

    @Autowired
    private UserRepo userRepo;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/test/password")
    public String testPassword(@RequestParam String username, @RequestParam String password) {
        User user = userRepo.findByUsername(username);
        if (user == null) {
            return "User not found: " + username;
        }
        
        boolean matches = passwordEncoder.matches(password, user.getPassword());
        return "Username: " + username + 
               "\nStored password: " + user.getPassword() + 
               "\nInput password: " + password + 
               "\nPassword matches: " + matches;
    }
    
    @GetMapping("/test/encode")
    public String encodePassword(@RequestParam String password) {
        return "Encoded: " + passwordEncoder.encode(password);
    }
}
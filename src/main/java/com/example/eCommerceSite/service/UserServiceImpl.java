package com.example.eCommerceSite.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.eCommerceSite.dto.UserRequestDto;
import com.example.eCommerceSite.dto.UserResponseDto;
import com.example.eCommerceSite.entity.User;
import com.example.eCommerceSite.exceptions.DuplicateResourceException;
import com.example.eCommerceSite.exceptions.InvalidDataException;
import com.example.eCommerceSite.exceptions.UserNotFoundException;
import com.example.eCommerceSite.mapper.UserMapper;
import com.example.eCommerceSite.repository.UserRepo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
public class UserServiceImpl implements UserService{

    @Autowired
    private UserRepo userRepo;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Transactional
    public UserResponseDto createUser(UserRequestDto userRequestDto) {
        validateUserRequest(userRequestDto);
        
        if (userRepo.findByUsername(userRequestDto.getUsername()) != null) {
            throw new DuplicateResourceException("Username already exists: " + userRequestDto.getUsername());
        }
        
        User user = UserMapper.toEntity(userRequestDto);
        user.setPassword(passwordEncoder.encode(userRequestDto.getPassword()));
        userRepo.save(user);
        return UserMapper.toResponseDto(user);
    }
    public UserResponseDto getUserById(Long id) {
        if (id == null || id <= 0) {
            throw new InvalidDataException("Invalid user ID: " + id);
        }
        
        User user = userRepo.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
        return UserMapper.toResponseDto(user);
    }
    
    @Transactional
    public UserResponseDto updateUser(Long id, UserRequestDto userRequestDto) {
        if (id == null || id <= 0) {
            throw new InvalidDataException("Invalid user ID: " + id);
        }
        
        validateUserRequest(userRequestDto);
        
        User user = userRepo.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
        
        UserMapper.updateEntity(user, userRequestDto);
        if (userRequestDto.getPassword() != null && !userRequestDto.getPassword().isEmpty()) {
            user.setPassword(passwordEncoder.encode(userRequestDto.getPassword()));
        }
        userRepo.save(user);
        return UserMapper.toResponseDto(user);
    }
    
    public String deleteUser(Long id) {
        if (id == null || id <= 0) {
            throw new InvalidDataException("Invalid user ID: " + id);
        }
        
        if (!userRepo.existsById(id)) {
            throw new UserNotFoundException(id);
        }
        
        userRepo.deleteById(id);
        return "User deleted successfully";
    }
    
    public Page<UserResponseDto> getUsersByPage(Pageable pageable) {
        Page<User> userPage = userRepo.findAll(pageable);
        return userPage.map(UserMapper::toResponseDto);
    }
    
    public List<UserResponseDto> getAllUsers() {
        return userRepo.findAll().stream()
                .map(UserMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    public UserResponseDto getUserByUsername(String username) {
        if (username == null || username.trim().isEmpty()) {
            throw new InvalidDataException("Username cannot be null or empty");
        }
        
        User user = userRepo.findByUsername(username);
        if (user == null) {
            throw new UserNotFoundException("User not found with username: " + username);
        }
        
        return UserMapper.toResponseDto(user);
    }

    public List<UserResponseDto> getUsersByRole(String role) {
        List<User> users = userRepo.findByRole(role);
        return users.stream()
                .map(UserMapper::toResponseDto)
                .collect(Collectors.toList());
    }
    
    private void validateUserRequest(UserRequestDto userRequestDto) {
        if (userRequestDto == null) {
            throw new InvalidDataException("User request cannot be null");
        }
        
        if (userRequestDto.getUsername() == null || userRequestDto.getUsername().trim().isEmpty()) {
            throw new InvalidDataException("Username is required");
        }
        
        if (userRequestDto.getEmail() == null || userRequestDto.getEmail().trim().isEmpty()) {
            throw new InvalidDataException("Email is required");
        }
        
        if (userRequestDto.getPassword() == null || userRequestDto.getPassword().length() < 6) {
            throw new InvalidDataException("Password must be at least 6 characters");
        }
        
        if (userRequestDto.getRole() == null || userRequestDto.getRole().trim().isEmpty()) {
            throw new InvalidDataException("Role is required");
        }
        
        if (!userRequestDto.getRole().matches("ADMIN|MANAGER|USER")) {
            throw new InvalidDataException("Role must be ADMIN, MANAGER, or USER");
        }
    }
}

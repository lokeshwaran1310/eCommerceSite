package com.example.eCommerceSite.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import com.example.eCommerceSite.repository.UserRepo;
import com.example.eCommerceSite.entity.User;
import com.example.eCommerceSite.dto.UserRequestDto;
import com.example.eCommerceSite.dto.UserResponseDto;
import com.example.eCommerceSite.exceptions.UserNotFoundException;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class UserServiceTest {

    @Mock
    private UserRepo userRepo;
    
    @Mock
    private PasswordEncoder passwordEncoder;
    
    @InjectMocks
    private UserServiceImpl userService;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllUsers() {
        List<User> users = new ArrayList<>();
        User user1 = new User();
        user1.setId(1L);
        user1.setUsername("john");
        user1.setEmail("john@test.com");
        user1.setRole("CUSTOMER");
        
        User user2 = new User();
        user2.setId(2L);
        user2.setUsername("jane");
        user2.setEmail("jane@test.com");
        user2.setRole("ADMIN");
        
        users.add(user1);
        users.add(user2);
        
        when(userRepo.findAll()).thenReturn(users);
        
        List<UserResponseDto> result = userService.getAllUsers();
        
        assertEquals(2, result.size());
        assertEquals("john", result.get(0).getUsername());
        assertEquals("jane", result.get(1).getUsername());
    }

    @Test
    void testCreateUser() {
        UserRequestDto requestDto = new UserRequestDto();
        requestDto.setUsername("testuser");
        requestDto.setEmail("test@test.com");
        requestDto.setPassword("password123");
        requestDto.setRole("USER");
        
        User savedUser = new User();
        savedUser.setId(1L);
        savedUser.setUsername("testuser");
        savedUser.setEmail("test@test.com");
        savedUser.setRole("CUSTOMER");
        
        when(userRepo.findByUsername("testuser")).thenReturn(null);
        when(passwordEncoder.encode(anyString())).thenReturn("encodedPassword");
        when(userRepo.save(any(User.class))).thenReturn(savedUser);
        
        UserResponseDto result = userService.createUser(requestDto);
        
        assertNotNull(result);
        assertEquals("testuser", result.getUsername());
        assertEquals("test@test.com", result.getEmail());
        verify(userRepo, times(1)).save(any(User.class));
    }

    @Test
    void testGetUserById() {
        User user = new User();
        user.setId(1L);
        user.setUsername("testuser");
        user.setEmail("test@test.com");
        user.setRole("CUSTOMER");
        
        when(userRepo.findById(1L)).thenReturn(Optional.of(user));
        
        UserResponseDto result = userService.getUserById(1L);
        
        assertNotNull(result);
        assertEquals("testuser", result.getUsername());
        assertEquals("test@test.com", result.getEmail());
    }

    @Test
    void testGetUserByIdNotFound() {
        when(userRepo.findById(1L)).thenReturn(Optional.empty());
        
        assertThrows(UserNotFoundException.class, () -> {
            userService.getUserById(1L);
        });
    }

    @Test
    void testDeleteUser() {
        when(userRepo.existsById(1L)).thenReturn(true);
        
        String result = userService.deleteUser(1L);
        
        assertEquals("User deleted successfully", result);
        verify(userRepo, times(1)).deleteById(1L);
    }
}
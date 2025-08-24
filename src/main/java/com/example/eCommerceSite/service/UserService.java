package com.example.eCommerceSite.service;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.example.eCommerceSite.dto.UserRequestDto;
import com.example.eCommerceSite.dto.UserResponseDto;

public interface UserService {
    UserResponseDto createUser(UserRequestDto userRequestDto);
    UserResponseDto getUserById(Long id);
    UserResponseDto updateUser(Long id, UserRequestDto userRequestDto);
    String deleteUser(Long id);
    List<UserResponseDto> getAllUsers();
    Page<UserResponseDto> getUsersByPage(Pageable pageable);
    UserResponseDto getUserByUsername(String username);
    List<UserResponseDto> getUsersByRole(String role);
}
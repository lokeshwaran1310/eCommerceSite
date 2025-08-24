package com.example.eCommerceSite.mapper;

import java.util.List;
import java.util.stream.Collectors;

import com.example.eCommerceSite.dto.OrderResponseDto;
import com.example.eCommerceSite.dto.UserRequestDto;
import com.example.eCommerceSite.dto.UserResponseDto;
import com.example.eCommerceSite.entity.User;

public class UserMapper {

    public static User toEntity(UserRequestDto dto) {
       User user=new User();
       user.setUsername(dto.getUsername());
       user.setEmail(dto.getEmail());
       user.setPassword(dto.getPassword());
       user.setRole(dto.getRole());

       return user;
    }

    public static UserResponseDto toResponseDto(User user) {
        List<OrderResponseDto> orderDtos = null;
        if (user.getOrders() != null) {
            orderDtos = user.getOrders().stream()
                    .map(OrderMapper::toResponseDto)
                    .collect(Collectors.toList());
        }
        
        return new UserResponseDto(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getRole(),
                orderDtos
        );
    }

    public static void updateEntity(User user, UserRequestDto userRequestDto) {
        user.setUsername(userRequestDto.getUsername());
        user.setEmail(userRequestDto.getEmail());
        user.setPassword(userRequestDto.getPassword());
        user.setRole(userRequestDto.getRole());
    }

}
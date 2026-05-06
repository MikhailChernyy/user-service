package com.example.user_service.service;

import com.example.user_service.dto.CreateUserRequestDto;
import com.example.user_service.dto.UpdateUserRequestDto;
import com.example.user_service.dto.UserResponseDto;

import java.util.List;
import java.util.UUID;

public interface UserService {

    UserResponseDto createUser(CreateUserRequestDto requestDto);

    UserResponseDto getUserById(UUID id);

    UserResponseDto getUserByUsername(String username);

    List<UserResponseDto> getAllUsers();

    UserResponseDto updateUser(UpdateUserRequestDto requestDto);

    void deleteUser(UUID id);
}

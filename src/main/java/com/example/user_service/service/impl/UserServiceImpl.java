package com.example.user_service.service.impl;

import com.example.user_service.dto.CreateUserRequestDto;
import com.example.user_service.dto.UpdateUserRequestDto;
import com.example.user_service.dto.UserResponseDto;
import com.example.user_service.entity.User;
import com.example.user_service.excpetion.ResourceAlreadyExistException;
import com.example.user_service.excpetion.ResourceNotFoundException;
import com.example.user_service.mapper.UserMapper;
import com.example.user_service.repository.UserRepository;
import com.example.user_service.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    private final UserMapper userMapper;

    @Override
    @Transactional
    public UserResponseDto createUser(CreateUserRequestDto requestDto) {
        if (userRepository.existsByUserName(requestDto.getUserName())) {
            throw new ResourceAlreadyExistException("Username already exists: " + requestDto.getUserName());
        }
        if (userRepository.existsByEmail(requestDto.getEmail())) {
            throw new ResourceAlreadyExistException("Email already exists: " + requestDto.getEmail());
        }

        User user = User.builder()
                .userName(requestDto.getUserName())
                .email(requestDto.getEmail())
                .passwordHash(requestDto.getPassword())
                .isActivate(true)
                .build();

        User savedUser = userRepository.saveAndFlush(user);

        return userMapper.toResponseDto(savedUser);
    }

    @Override
    public UserResponseDto getUserById(UUID id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));

        return userMapper.toResponseDto(user);
    }

    @Override
    public UserResponseDto getUserByUsername(String username) {
        User user = userRepository.findByUserName(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with username: " + username));

        return userMapper.toResponseDto(user);
    }

    @Override
    public List<UserResponseDto> getAllUsers() {
        return userRepository.findAll().stream()
                .map(userMapper::toResponseDto)
                .toList();
    }

    @Override
    @Transactional
    public UserResponseDto updateUser(UpdateUserRequestDto requestDto) {
        User user = userRepository.findByEmail(requestDto.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + requestDto.getEmail()));

        if (requestDto.getEmail() != null && !requestDto.getEmail().equals(user.getEmail())) {
            if (userRepository.existsByEmail(requestDto.getEmail())) {
                throw new ResourceAlreadyExistException("Email already exists: " + requestDto.getEmail());
            }
            user.setEmail(requestDto.getEmail());
        }

        if(requestDto.getPassword() != null && !requestDto.getPassword().equals(user.getPasswordHash())) {
            user.setPasswordHash(requestDto.getPassword());
        }

        if (requestDto.getIsActivate() != null) {
            user.setActivate(requestDto.getIsActivate());
        }
        User savedUser = userRepository.save(user);

        return userMapper.toResponseDto(savedUser);
    }

    @Override
    @Transactional
    public void deleteUser(UUID id) {
        if (!userRepository.existsById(id)) {
            throw new ResourceNotFoundException("User not found with id: " + id);
        }

        userRepository.deleteById(id);
    }
}

package com.example.user_service.controller;

import com.example.user_service.dto.CreateUserRequestDto;
import com.example.user_service.dto.PingResponseDto;
import com.example.user_service.dto.UpdateUserRequestDto;
import com.example.user_service.dto.UserResponseDto;
import com.example.user_service.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/ping")
    @Operation(summary = "Проверка отклика сервиса User")
    public PingResponseDto ping() {
        System.out.println("ping");
        return new PingResponseDto("OK");
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponseDto createUser(@Valid CreateUserRequestDto requestDto) {
        return userService.createUser(requestDto);
    }

    @GetMapping("/{userId}")
    public UserResponseDto getUser(@PathVariable UUID userId) {
        return userService.getUserById(userId);
    }

    @GetMapping("/username/{userName}")
    public UserResponseDto getUserByName(@PathVariable String userName) {
        return userService.getUserByUsername(userName);
    }

    @GetMapping
    public List<UserResponseDto> getAllUsers() {
        return userService.getAllUsers();
    }

    @PutMapping
    public UserResponseDto updateUser(UpdateUserRequestDto requestDto) {
        return userService.updateUser(requestDto);
    }

    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteUser(@RequestParam UUID userId) {
        userService.deleteUser(userId);
    }
}

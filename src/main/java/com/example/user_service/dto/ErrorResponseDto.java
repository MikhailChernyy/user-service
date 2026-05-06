package com.example.user_service.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class ErrorResponseDto {

    private String message;

    private String error;

    private String path;

    private int status;

    private LocalDateTime timestamp;
}

package com.soohyun.nutrition_api.exception;

import java.time.LocalDateTime;
import java.util.Map;

public record ErrorResponseDto(
    int status,
    String message,
    LocalDateTime timestamp,
    String path,
    Map<String, String> validationErrors
) {
    public ErrorResponseDto(int status, String message, String path) {
        this(status, message, LocalDateTime.now(), path, null);
    }

    public ErrorResponseDto(int status, String message, String path, Map<String, String> validationErrors) {
        this(status, message, LocalDateTime.now(), path, validationErrors);
    }
}
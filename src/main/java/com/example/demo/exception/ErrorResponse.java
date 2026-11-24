package com.example.demo.exception;

import java.time.LocalDateTime;
import java.util.Map;

public record ErrorResponse(
    int status,
    String message,
    LocalDateTime timestamp,
    Map<String, String> validationErrors
) {
    public static ErrorResponse of(int status, String message) {
        return new ErrorResponse(status, message, LocalDateTime.now(), null);
    }

    public static ErrorResponse of(int status, String message, Map<String, String> validationErrors) {
        return new ErrorResponse(status, message, LocalDateTime.now(), validationErrors);
    }
}
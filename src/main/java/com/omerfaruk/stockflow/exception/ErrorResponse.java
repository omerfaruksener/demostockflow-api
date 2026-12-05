package com.omerfaruk.stockflow.exception;

import java.time.LocalDateTime;
import java.util.Map;

public record ErrorResponse (
        int status,
        String error,
        String message,
        LocalDateTime timestamp,
        Map<String, String> validationErrors
) {
    public static ErrorResponse of(int status, String error, String message) {
        return new ErrorResponse(status, error, message, LocalDateTime.now(), null);
    }
}

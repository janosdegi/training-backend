package com.training.training_backend.exception;


import java.time.LocalDateTime;
import java.util.List;

public record ErrorResponse(
    String error,
    String message,
    LocalDateTime timestamp,
    List<ValidationErrorDetail> details
) {
}

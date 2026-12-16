package com.training.training_backend.exception;

public record ValidationErrorDetail(String field,
                                    String message) {
}

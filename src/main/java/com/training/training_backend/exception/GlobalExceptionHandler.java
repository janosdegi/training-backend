package com.training.training_backend.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(VisitorNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleVisitorNotFoundException(VisitorNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                new ErrorResponse("NOT_FOUND", "Visitor not found, visitorNumber: " + e.getMessage(),
                        LocalDateTime.now(), List.of())
        );
    }
}

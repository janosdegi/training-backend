package com.training.training_backend.exception;

public class VisitorNotFoundException extends RuntimeException {
    public VisitorNotFoundException(String visitorNumber) {
        super(visitorNumber);
    }
}

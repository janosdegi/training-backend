package com.training.training_backend.domain;

import java.util.UUID;

public final class VisitorNumberGenerator {

    private VisitorNumberGenerator() {}

    public static String generate() {
        return "VISITOR-" + UUID.randomUUID();
    }
}

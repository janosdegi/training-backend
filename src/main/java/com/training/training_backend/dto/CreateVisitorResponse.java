package com.training.training_backend.dto;


import com.training.training_backend.domain.Visitor;

import java.time.LocalDate;

public record CreateVisitorResponse(
        String visitorNumber,
        String firstName,
        String lastName,
        LocalDate dateOfBirth
) {
        public static CreateVisitorResponse from(Visitor visitor) {
                return new CreateVisitorResponse(visitor.getVisitorNumber(),
                        visitor.getFirstName(), visitor.getLastName(), visitor.getDateOfBirth()
                );
        }
}

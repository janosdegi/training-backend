package com.training.training_backend.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record CreateVisitorRequest(

        @NotBlank
        @Size(max = 100)
        String firstName,

        @NotBlank
        @Size(max = 100)
        String lastName,

        @NotNull(message = "Date Of Birth is required")
        @PastOrPresent
        //@JsonFormat(pattern = "dd.MM.yyyy") - custom pattern
        LocalDate dateOfBirth
) {
}

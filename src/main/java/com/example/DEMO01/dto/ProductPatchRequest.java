package com.example.DEMO01.dto;

import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record ProductPatchRequest(

        @Size(min = 1, message = "name cannot be empty")
        String name,

        @Positive(message = "price must be positive")
        BigDecimal price,

        @PositiveOrZero(message = "quantity cannot be negative")
        Integer quantity
) {}

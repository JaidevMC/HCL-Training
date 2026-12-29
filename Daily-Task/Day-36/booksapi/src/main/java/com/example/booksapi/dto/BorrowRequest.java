package com.example.booksapi.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record BorrowRequest(

        @NotNull(message = "Quantity is required")
        @Positive(message = "Borrow quantity must be greater than zero")
        Integer quantity

) {
}
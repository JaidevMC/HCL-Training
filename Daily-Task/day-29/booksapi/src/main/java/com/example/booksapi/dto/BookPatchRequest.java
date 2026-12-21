package com.example.booksapi.dto;

public record BookPatchRequest(
        String title,
        String author,
        String category,
        Integer quantity
) {
}
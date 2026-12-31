
package com.example.booksapi.dto;

public record BookResponse(
        Long id,
        String title,
        String author,
        String category,
        int quantity,
        String isbn
) {
}

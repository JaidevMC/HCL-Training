
package com.example.booksapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AuthorRequest(

        @NotBlank(message = "Author name is required")
        @Size(max = 100, message = "Author name must not exceed 100 characters")
        String name

) {
}

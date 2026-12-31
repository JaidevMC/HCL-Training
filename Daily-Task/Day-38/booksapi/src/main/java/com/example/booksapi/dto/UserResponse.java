
package com.example.booksapi.dto;

import com.example.booksapi.entity.Role;

public record UserResponse(
        Long id,
        String username,
        String email,
        Role role
) {
}

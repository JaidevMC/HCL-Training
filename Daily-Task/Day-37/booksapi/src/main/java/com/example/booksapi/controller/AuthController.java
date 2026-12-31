
package com.example.booksapi.controller;

import com.example.booksapi.dto.RegisterRequest;
import com.example.booksapi.dto.UserResponse;
import com.example.booksapi.service.AuthService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(
            @Valid @RequestBody RegisterRequest request) {

        UserResponse response = authService.register(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/me")
    public ResponseEntity<String> currentUser(
            Authentication authentication) {

        return ResponseEntity.ok(
                "Logged in as: " + authentication.getName()
        );
    }
}

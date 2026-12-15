package com.library.backend.controller;

import com.library.backend.User;
import com.library.backend.service.AuthService;
import org.springframework.web.bind.annotation.*;
import com.library.backend.dto.LoginRequest;
import com.library.backend.dto.LoginResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import com.library.backend.dto.LibrarianRegisterRequest;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public String registerUser(@RequestBody User user) {

        return authService.register(user);
    }

    @PostMapping("/login")
    public LoginResponse loginUser(@RequestBody LoginRequest request) {

        return authService.login(
                request.getEmail(),
                request.getPassword()
        );
    }

    @GetMapping("/admin-test")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public String adminTest() {

        return "Welcome Admin! Access granted.";
    }

    @PostMapping("/create-librarian")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public String createLibrarian(
            @RequestBody LibrarianRegisterRequest request) {

        return authService.createLibrarian(
                request.getUsername(),
                request.getEmail(),
                request.getPassword()
        );
    }
}
package com.library.backend.controller;

import com.library.backend.User;
import com.library.backend.service.AuthService;
import org.springframework.web.bind.annotation.*;
import com.library.backend.dto.LoginRequest;
import com.library.backend.dto.LoginResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import com.library.backend.dto.LibrarianRegisterRequest;
import org.springframework.security.core.Authentication;
import com.library.backend.dto.UserProfileResponse;
import com.library.backend.dto.ProfileUpdateRequest;
import com.library.backend.dto.ChangePasswordRequest;
import org.springframework.http.ResponseEntity;
import com.library.backend.dto.ForgotPasswordRequest;
import com.library.backend.dto.ResetPasswordRequest;
import com.library.backend.service.PasswordResetService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    private final AuthService authService;
    private final PasswordResetService passwordResetService;

    public AuthController(AuthService authService,
                          PasswordResetService passwordResetService) {
        this.authService = authService;
        this.passwordResetService = passwordResetService;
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

    @GetMapping("/profile")
    public UserProfileResponse getProfile(Authentication authentication) {

        return authService.getProfile(authentication.getName());
    }

    @PutMapping("/profile")
    public UserProfileResponse updateProfile(
            Authentication authentication,
            @RequestBody ProfileUpdateRequest request) {

        String currentEmail = authentication.getName();

        return authService.updateProfile(currentEmail, request);
    }

    @PutMapping("/change-password")
    public ResponseEntity<String> changePassword(
            Authentication authentication,
            @RequestBody ChangePasswordRequest request) {

        String email = authentication.getName();

        authService.changePassword(email, request);

        return ResponseEntity.ok(
                "Password changed successfully"
        );
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<String> forgotPassword(
            @RequestBody ForgotPasswordRequest request) {

        passwordResetService.forgotPassword(request.getEmail());

        return ResponseEntity.ok(
                "If an account exists with this email, a password reset link has been sent."
        );
    }

    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword(
            @RequestBody ResetPasswordRequest request) {

        passwordResetService.resetPassword(request);

        return ResponseEntity.ok("Password reset successfully");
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
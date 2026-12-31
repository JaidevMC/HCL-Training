
package com.example.booksapi.service;

import com.example.booksapi.dto.RegisterRequest;
import com.example.booksapi.dto.UserResponse;
import com.example.booksapi.dto.LoginRequest;
import com.example.booksapi.dto.AuthResponse;

import com.example.booksapi.entity.Role;
import com.example.booksapi.entity.User;
import com.example.booksapi.repository.UserRepository;
import com.example.booksapi.security.JwtService;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.booksapi.dto.RefreshRequest;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final RefreshTokenService refreshTokenService;

    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService,
            RefreshTokenService refreshTokenService) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.refreshTokenService = refreshTokenService;
    }

    // User Registration
    public UserResponse register(RegisterRequest request) {

        if (userRepository.existsByUsername(request.getUsername())) {
            throw new IllegalArgumentException("Username already exists");
        }

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }

        User user = new User();

        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.USER);

        User savedUser = userRepository.save(user);

        return new UserResponse(
                savedUser.getId(),
                savedUser.getUsername(),
                savedUser.getEmail(),
                savedUser.getRole()
        );
    }

    // JWT Login
    public AuthResponse login(LoginRequest request) {

        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Invalid username or password"
                        ));

        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword())) {

            throw new IllegalArgumentException(
                    "Invalid username or password"
            );
        }

        UserDetails userDetails =
                org.springframework.security.core.userdetails.User
                        .withUsername(user.getUsername())
                        .password(user.getPassword())
                        .authorities("ROLE_" + user.getRole().name())
                        .build();

        String accessToken =
                jwtService.generateAccessToken(userDetails);

        String refreshToken =
                jwtService.generateRefreshToken(userDetails);

        // Store refresh-token hash in MySQL
        refreshTokenService.storeRefreshToken(user, refreshToken);

        return new AuthResponse(
                accessToken,
                refreshToken,
                300
        );
    }


    @Transactional
    public AuthResponse refresh(String rawRefreshToken) {

        // Validate the refresh token against JWT and database
        String username =
                refreshTokenService.validateRefreshToken(rawRefreshToken);

        User user = userRepository.findByUsername(username)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found"));

        UserDetails userDetails =
                org.springframework.security.core.userdetails.User
                        .withUsername(user.getUsername())
                        .password(user.getPassword())
                        .authorities("ROLE_" + user.getRole().name())
                        .build();

        // Generate new tokens
        String newAccessToken =
                jwtService.generateAccessToken(userDetails);

        String newRefreshToken =
                jwtService.generateRefreshToken(userDetails);

        // Revoke old refresh token
        refreshTokenService.revokeRefreshToken(rawRefreshToken);

        // Store new refresh token (hash only)
        refreshTokenService.storeRefreshToken(user, newRefreshToken);

        return new AuthResponse(
                newAccessToken,
                newRefreshToken,
                300
        );
    }

    @Transactional
    public void logout(String rawRefreshToken) {

        // Revoke the supplied refresh token
        refreshTokenService.revokeRefreshToken(rawRefreshToken);
    }

}
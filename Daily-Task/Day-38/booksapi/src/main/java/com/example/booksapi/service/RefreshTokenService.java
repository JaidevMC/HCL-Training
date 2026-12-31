
package com.example.booksapi.service;

import com.example.booksapi.entity.RefreshToken;
import com.example.booksapi.entity.User;
import com.example.booksapi.repository.RefreshTokenRepository;
import com.example.booksapi.security.JwtService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.util.HexFormat;

import com.example.booksapi.exception.InvalidRefreshTokenException;

@Service
public class RefreshTokenService {

    private final RefreshTokenRepository refreshTokenRepository;
    private final JwtService jwtService;

    public RefreshTokenService(
            RefreshTokenRepository refreshTokenRepository,
            JwtService jwtService) {

        this.refreshTokenRepository = refreshTokenRepository;
        this.jwtService = jwtService;
    }

    // Convert the raw token into a SHA-256 hash
    private String hashToken(String token) {

        try {
            MessageDigest digest =
                    MessageDigest.getInstance("SHA-256");

            byte[] hash = digest.digest(
                    token.getBytes(StandardCharsets.UTF_8)
            );

            return HexFormat.of().formatHex(hash);

        } catch (NoSuchAlgorithmException exception) {
            throw new IllegalStateException(
                    "Unable to hash refresh token",
                    exception
            );
        }
    }

    // Save a refresh token hash in the database
    @Transactional
    public void storeRefreshToken(User user, String rawToken) {

        // Allow only one active refresh token per user
        refreshTokenRepository
                .findAllByUserAndRevokedFalse(user)
                .forEach(token -> token.setRevoked(true));

        RefreshToken refreshToken = new RefreshToken();

        refreshToken.setTokenHash(hashToken(rawToken));
        refreshToken.setExpiryDate(
                jwtService.extractExpiration(rawToken).toInstant()
        );
        refreshToken.setRevoked(false);
        refreshToken.setUser(user);

        refreshTokenRepository.save(refreshToken);
    }

    // Validate refresh token and return its username
    @Transactional(readOnly = true)
    public String validateRefreshToken(String rawToken) {

        if (!jwtService.isRefreshTokenValid(rawToken)) {
            throw new IllegalArgumentException(
                    "Invalid or expired refresh token"
            );
        }

        RefreshToken storedToken = refreshTokenRepository
                .findByTokenHash(hashToken(rawToken))
                .orElseThrow(() -> new IllegalArgumentException(
                        "Refresh token not found"
                ));

        if (storedToken.isRevoked()
                || storedToken.getExpiryDate().isBefore(Instant.now())) {

            throw new IllegalArgumentException(
                    "Refresh token has expired or been revoked"
            );
        }

        String username = jwtService.extractUsername(rawToken);

        if (!username.equals(storedToken.getUser().getUsername())) {
            throw new IllegalArgumentException(
                    "Refresh token user mismatch"
            );
        }

        return username;
    }

    // Revoke an existing refresh token
    @Transactional
    public void revokeRefreshToken(String rawToken) {

        String tokenHash = hashToken(rawToken);

        refreshTokenRepository.findByTokenHash(tokenHash)
                .ifPresent(token -> token.setRevoked(true));
    }
}

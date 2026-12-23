package com.library.backend.repository;

import com.library.backend.PasswordResetToken;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;

import java.util.Optional;

public interface PasswordResetTokenRepository
        extends JpaRepository<PasswordResetToken, Long> {

    Optional<PasswordResetToken> findByTokenAndExpiryDateAfter(
            String token,
            LocalDateTime currentTime
    );

    void deleteByUserId(Long userId);
}
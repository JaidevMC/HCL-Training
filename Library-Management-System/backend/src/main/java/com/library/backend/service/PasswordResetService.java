package com.library.backend.service;

import com.library.backend.PasswordResetToken;
import com.library.backend.User;
import com.library.backend.dto.ResetPasswordRequest;
import com.library.backend.repository.PasswordResetTokenRepository;
import com.library.backend.repository.UserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Base64;

@Service
public class PasswordResetService {

    private final UserRepository userRepository;
    private final PasswordResetTokenRepository tokenRepository;
    private final EmailService emailService;
    private final PasswordEncoder passwordEncoder;

    public PasswordResetService(
            UserRepository userRepository,
            PasswordResetTokenRepository tokenRepository,
            EmailService emailService,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.tokenRepository = tokenRepository;
        this.emailService = emailService;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public void forgotPassword(String email) {

        userRepository.findByEmail(email).ifPresent(user -> {

            tokenRepository.deleteByUserId(user.getId());

            byte[] randomBytes = new byte[32];
            new SecureRandom().nextBytes(randomBytes);

            String token = Base64.getUrlEncoder()
                    .withoutPadding()
                    .encodeToString(randomBytes);

            PasswordResetToken resetToken = new PasswordResetToken(
                    token,
                    user,
                    LocalDateTime.now().plusMinutes(15)
            );

            tokenRepository.save(resetToken);

            emailService.sendPasswordResetEmail(user.getEmail(), token);
        });
    }

    @Transactional
    public void resetPassword(ResetPasswordRequest request) {

        if (!request.getNewPassword().equals(request.getConfirmPassword())) {
            throw new RuntimeException("Passwords do not match");
        }

        if (request.getNewPassword().length() < 3) {
            throw new RuntimeException(
                    "Password must contain at least 3 characters"
            );
        }

        PasswordResetToken resetToken = tokenRepository
                .findByTokenAndExpiryDateAfter(
                        request.getToken(),
                        LocalDateTime.now()
                )
                .orElseThrow(() ->
                        new RuntimeException("Invalid or expired reset link")
                );

        User user = resetToken.getUser();

        user.setPassword(
                passwordEncoder.encode(request.getNewPassword())
        );

        userRepository.save(user);

        tokenRepository.delete(resetToken);
    }
}
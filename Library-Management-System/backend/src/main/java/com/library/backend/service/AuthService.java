package com.library.backend.service;

import com.library.backend.repository.UserRepository;
import org.springframework.stereotype.Service;
import com.library.backend.User;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import java.util.Optional;
import com.library.backend.dto.LoginResponse;
import com.library.backend.Member;
import com.library.backend.repository.MemberRepository;
import com.library.backend.dto.UserProfileResponse;
import com.library.backend.dto.ProfileUpdateRequest;
import com.library.backend.dto.ChangePasswordRequest;
import org.springframework.security.crypto.password.PasswordEncoder;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository,
                       JwtService jwtService, MemberRepository memberRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
        this.memberRepository = memberRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public String register(User user) {

        if (userRepository.existsByEmail(user.getEmail())) {
            return "Email already registered";
        }

        if (userRepository.existsByUsername(user.getUsername())) {
            return "Username already taken";
        }

        if (user.getRole() == null ||
                (!user.getRole().equalsIgnoreCase("STUDENT")
                        && !user.getRole().equalsIgnoreCase("FACULTY"))) {

            return "Only Student and Faculty registration is allowed";
        }

        user.setRole(user.getRole().toUpperCase());

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        userRepository.save(user);

        Member member = new Member(
                user.getUsername(),
                user.getEmail(),
                user.getPhone(),
                user.getRole(),
                java.time.LocalDate.now()
        );

        memberRepository.save(member);

        return "User registered successfully";
    }

    public LoginResponse login(String email, String password) {

        Optional<User> userOptional =
                userRepository.findByEmail(email);

        if (userOptional.isEmpty()) {
            return new LoginResponse(
                    "User not found", null, null, null, null
            );
        }

        User user = userOptional.get();

        if (!passwordEncoder.matches(password, user.getPassword())) {
            return new LoginResponse(
                    "Invalid password", null, null, null, null
            );
        }

        String token = jwtService.generateToken(
                user.getEmail(),
                user.getRole()
        );

        return new LoginResponse(
                "Login successful",
                user.getUsername(),
                user.getEmail(),
                user.getRole(),
                token
        );
    }

    public String createLibrarian(
            String username,
            String email,
            String password) {

        if (userRepository.existsByEmail(email)) {
            throw new RuntimeException("Email already exists");
        }

        if (userRepository.existsByUsername(username)) {
            throw new RuntimeException("Username already exists");
        }

        User librarian = new User(
                username,
                email,
                passwordEncoder.encode(password),
                "",
                "LIBRARIAN"
        );

        userRepository.save(librarian);

        return "Librarian account created successfully!";
    }

    public UserProfileResponse getProfile(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        return new UserProfileResponse(
                user.getUsername(),
                user.getEmail(),
                user.getPhone(),
                user.getRole()
        );
    }


    public UserProfileResponse updateProfile(
            String currentEmail,
            ProfileUpdateRequest request) {

        User user = userRepository.findByEmail(currentEmail)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        if (!currentEmail.equalsIgnoreCase(request.getEmail())
                && userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already registered");
        }

        if (!user.getUsername().equalsIgnoreCase(request.getUsername())
                && userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username already taken");
        }

        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());

        userRepository.save(user);

        memberRepository.findByEmail(currentEmail).ifPresent(member -> {
            member.setName(request.getUsername());
            member.setEmail(request.getEmail());
            member.setPhone(request.getPhone());
            memberRepository.save(member);
        });

        return new UserProfileResponse(
                user.getUsername(),
                user.getEmail(),
                user.getPhone(),
                user.getRole()
        );
    }

    public void changePassword(
            String email,
            ChangePasswordRequest request) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        if (!passwordEncoder.matches(
                request.getCurrentPassword(),
                user.getPassword())) {

            throw new RuntimeException("Current password is incorrect");
        }

        if (!request.getNewPassword().equals(
                request.getConfirmPassword())) {

            throw new RuntimeException("New passwords do not match");
        }

        if (passwordEncoder.matches(
                request.getNewPassword(),
                user.getPassword())) {

            throw new RuntimeException(
                    "New password must be different from current password");
        }

        user.setPassword(
                passwordEncoder.encode(request.getNewPassword()));

        userRepository.save(user);
    }
}
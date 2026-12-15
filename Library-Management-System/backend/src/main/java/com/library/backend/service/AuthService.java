package com.library.backend.service;

import com.library.backend.repository.UserRepository;
import org.springframework.stereotype.Service;
import com.library.backend.User;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import java.util.Optional;
import com.library.backend.dto.LoginResponse;
import com.library.backend.Member;
import com.library.backend.repository.MemberRepository;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    private final JwtService jwtService;
    private final MemberRepository memberRepository;

    public AuthService(UserRepository userRepository,
                       JwtService jwtService, MemberRepository memberRepository) {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
        this.memberRepository = memberRepository;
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
                "",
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
                "LIBRARIAN"
        );

        userRepository.save(librarian);

        return "Librarian account created successfully!";
    }
}
package com.library.backend;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.library.backend.repository.UserRepository;

@Configuration
public class AdminBootstrapRunner {

    @Bean
    public CommandLineRunner createAdmin(
            UserRepository userRepository) {

        return args -> {

            if (!userRepository.existsByEmail("admin@booknest.com")) {

                BCryptPasswordEncoder encoder =
                        new BCryptPasswordEncoder();

                User admin = new User(
                        "BookNest Admin",
                        "admin@booknest.com",
                        encoder.encode("Admin@123"),
                        "",
                        "ADMIN"
                );

                userRepository.save(admin);

                System.out.println("Admin account created successfully!");
            }
        };
    }
}
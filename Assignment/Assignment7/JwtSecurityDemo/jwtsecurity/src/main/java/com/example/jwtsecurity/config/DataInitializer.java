
package com.example.jwtsecurity.config;

import com.example.jwtsecurity.entity.User;
import com.example.jwtsecurity.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initializeUsers(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {

            if (userRepository.findByUsername("admin").isEmpty()) {

                User admin = new User(
                        "admin",
                        passwordEncoder.encode("admin123"),
                        "ROLE_ADMIN"
                );

                userRepository.save(admin);
            }

            if (userRepository.findByUsername("student").isEmpty()) {

                User student = new User(
                        "student",
                        passwordEncoder.encode("student123"),
                        "ROLE_STUDENT"
                );

                userRepository.save(student);
            }

            System.out.println("Test users initialized successfully!");
        };
    }
}

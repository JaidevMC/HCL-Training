
package com.example.booksapi.config;

import com.example.booksapi.entity.Role;
import com.example.booksapi.entity.User;
import com.example.booksapi.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initializeAdmin(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            @Value("${app.admin.username:admin}") String username,
            @Value("${app.admin.email:admin@booksapi.com}") String email,
            @Value("${app.admin.password:Admin@12345}") String password) {

        return args -> {

            if (!userRepository.existsByUsername(username)) {

                User admin = new User(
                        username,
                        email,
                        passwordEncoder.encode(password),
                        Role.ADMIN
                );

                userRepository.save(admin);

                System.out.println("Admin account initialized.");
            }
        };
    }
}

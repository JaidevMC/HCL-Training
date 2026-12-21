
package com.example.jwtsecurity.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test")
public class TestController {

    @GetMapping("/public")
    public String publicEndpoint() {
        return "This is a public endpoint. No token required.";
    }

    @GetMapping("/admin")
    public String adminEndpoint() {
        return "Welcome Admin! You have ADMIN access.";
    }

    @GetMapping("/student")
    public String studentEndpoint() {
        return "Welcome Student! You have STUDENT access.";
    }

    @GetMapping("/user")
    public String userEndpoint() {
        return "Welcome! Both ADMIN and STUDENT can access this endpoint.";
    }
}

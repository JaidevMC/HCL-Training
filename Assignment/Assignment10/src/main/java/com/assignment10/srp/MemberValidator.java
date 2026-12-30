package com.assignment10.srp;

public class MemberValidator {

    public void validate(String name, String email) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }

        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Invalid email");
        }

        System.out.println("Member information validated.");
    }
}
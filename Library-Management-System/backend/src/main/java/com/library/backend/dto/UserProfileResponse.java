package com.library.backend.dto;

public class UserProfileResponse {

    private String username;
    private String email;
    private String phone;
    private String role;

    public UserProfileResponse(String username, String email,String phone, String role) {
        this.username = username;
        this.email = email;
        this.phone = phone;
        this.role = role;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getRole() {
        return role;
    }
}
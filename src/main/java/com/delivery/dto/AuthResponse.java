package com.delivery.dto;

public class AuthResponse {
    private String token;
    private String role;
    private String phone;

    public AuthResponse(String token, String role, String phone) {
        this.token = token;
        this.role = role;
        this.phone = phone;
    }

    public String getToken() { return token; }

    public void setToken(String token) { this.token = token; }

    public String getRole() { return role; }

    public void setRole(String role) { this.role = role; }

    public String getPhone() { return phone; }

    public void setPhone(String phone) { this.phone = phone; }
}
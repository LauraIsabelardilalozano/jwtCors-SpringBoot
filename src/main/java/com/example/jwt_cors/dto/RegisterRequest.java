package com.example.jwt_cors.dto;

import com.example.jwt_cors.model.Role;

public class RegisterRequest {
    private String username;
    private String password;
    private Role role;

    // Getters y Setters necesarios para que Spring asigne los valores
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }
}

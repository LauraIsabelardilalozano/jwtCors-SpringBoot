package com.example.jwt_cors.dto;

public record AdminPanelResponse(
        String title,
        Long userId,
        String username,
        String role,
        Object permissions
) {}

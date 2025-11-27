package com.example.jwt_cors.controller;

import com.example.jwt_cors.model.User;
import com.example.jwt_cors.service.UserService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Solo ADMIN puede acceder
    @GetMapping("/panel")
    @PreAuthorize("hasRole('ADMIN')")
    public AdminPanelResponse adminPanel(Authentication auth) {

        // Obtener username desde el token
        String username = auth.getName();

        // Recuperar datos completos del usuario desde Postgres
        User user = userService.findByUsername(username);

        return new AdminPanelResponse(
                "Panel administrativo",
                user.getId(),
                user.getUsername(),
                user.getRole().name(),
                user.getRole().permissions // <-- AQUÍ USAMOS TUS PERMISOS
        );
    }

    // --- Response DTO ---
    public record AdminPanelResponse(
            String title,
            Long userId,
            String username,
            String role,
            Object permissions
    ) {}
}

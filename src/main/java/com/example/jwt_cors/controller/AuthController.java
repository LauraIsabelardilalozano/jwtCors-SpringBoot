package com.example.jwt_cors.controller;
import com.example.jwt_cors.dto.LoginRequest;
import com.example.jwt_cors.dto.RegisterRequest;
import com.example.jwt_cors.model.Role;
import com.example.jwt_cors.model.User;
import com.example.jwt_cors.service.JwtUtil;
import com.example.jwt_cors.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService users;
    private final JwtUtil jwt;

    public AuthController(UserService users, JwtUtil jwt) {
        this.users = users;
        this.jwt = jwt;
    }

    @PostMapping("/register")
    public User register(@RequestBody RegisterRequest request) {
        return users.register(request.getUsername(), request.getPassword(), request.getRole());
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {

        User u = users.findByUsername(request.getUsername());

        if (u == null || !users.checkPassword(request.getPassword(), u.getPassword())) {
            throw new RuntimeException("Credenciales inválidas");
        }

        return jwt.generateToken(u.getUsername(), u.getRole());
    }
}
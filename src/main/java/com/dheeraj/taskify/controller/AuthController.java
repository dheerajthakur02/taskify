package com.dheeraj.taskify.controller;

import com.dheeraj.taskify.dto.AuthResponse;
import com.dheeraj.taskify.dto.LoginRequest;
import com.dheeraj.taskify.dto.RegisterRequest;
import com.dheeraj.taskify.service.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public AuthResponse register(
            @RequestBody RegisterRequest registerRequest) {

        return authService.register(registerRequest);
    }

    @PostMapping("/login")
    public AuthResponse login(
            @RequestBody LoginRequest loginRequest) {

        return authService.login(loginRequest);
    }
}
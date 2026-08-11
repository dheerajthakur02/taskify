package com.dheeraj.taskify.service;

import com.dheeraj.taskify.dto.AuthResponse;
import com.dheeraj.taskify.dto.LoginRequest;
import com.dheeraj.taskify.dto.RegisterRequest;

public interface AuthService {

    AuthResponse register(RegisterRequest registerRequest);
    AuthResponse login(LoginRequest loginRequest);
}
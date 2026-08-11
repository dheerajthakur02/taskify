package com.dheeraj.taskify.service;

import com.dheeraj.taskify.dto.AuthResponse;
import com.dheeraj.taskify.dto.LoginRequest;
import com.dheeraj.taskify.dto.RegisterRequest;
import com.dheeraj.taskify.entity.User;
import com.dheeraj.taskify.exception.InvalidCredentialsException;
import com.dheeraj.taskify.repository.UserRepository;
import com.dheeraj.taskify.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    public AuthServiceImpl(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Override
    public AuthResponse register(RegisterRequest registerRequest) {

        if (userRepository.existsByEmail(registerRequest.getEmail())) {
            throw new RuntimeException("Email already registered");
        }

        User user = new User();

        user.setName(registerRequest.getName());
        user.setEmail(registerRequest.getEmail());

        String encodedPassword =
                passwordEncoder.encode(registerRequest.getPassword());

        user.setPassword(encodedPassword);

        userRepository.save(user);

        return new AuthResponse("Registration successful");
    }
    @Override
    public AuthResponse login(LoginRequest loginRequest) {

        User user = userRepository.findByEmail(loginRequest.getEmail())
                .orElseThrow(() ->
                        new InvalidCredentialsException(
                                "Invalid email or password"
                        ));

        if (!passwordEncoder.matches(
                loginRequest.getPassword(),
                user.getPassword())) {

            throw new InvalidCredentialsException(
                    "Invalid email or password"
            );
        }

        String token = jwtService.generateToken(user.getEmail());

        return new AuthResponse("Login successful", token);
    }
}
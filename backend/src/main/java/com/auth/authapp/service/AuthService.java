package com.auth.authapp.service;

import com.auth.authapp.dto.LoginRequest;
import com.auth.authapp.dto.RegisterRequest;
import com.auth.authapp.dto.UpdateRequest;
import com.auth.authapp.model.Role;
import com.auth.authapp.model.User;
import com.auth.authapp.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import com.auth.authapp.dto.AuthResponse;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository, JwtService jwtService) {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
    }

    public AuthResponse register(RegisterRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        String hashedPassword = passwordEncoder.encode(request.getPassword());

        User user = new User(request.getEmail(), hashedPassword);
        user.setRole(Role.USER);
        userRepository.save(user);

        String token = jwtService.generateToken(user);

        return new AuthResponse(token);
    }

    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail()).orElse(null);

        if (user == null) {
            throw new RuntimeException("Invalid credentials");
        }

        boolean passwordMatches = passwordEncoder.matches(request.getPassword(), user.getPassword());

        if (!passwordMatches) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = jwtService.generateToken(user);

        return new AuthResponse(token);
    }

    public String updateProfile(String currentEmail, UpdateRequest request) {

        User user = userRepository.findByEmail(currentEmail).orElse(null);

        if (user == null) {
            throw new RuntimeException("User not found");
        }

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already in use");
        }

        if (request.getEmail() != null) {
            user.setEmail(request.getEmail());
        }

        if (request.getPassword() != null) {
            String hashed = passwordEncoder.encode(request.getPassword());
            user.setPassword(hashed);
        }

        userRepository.save(user);

        return "Profile updated!";
    }

    public String deleteUser(String email) {
        User user = userRepository.findByEmail(email).orElse(null);

        if (user == null) {
            throw new RuntimeException("User not found");
        }

        userRepository.delete(user);

        return "User deleted!";
    }
}

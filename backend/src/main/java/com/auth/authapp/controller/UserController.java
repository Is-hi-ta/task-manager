package com.auth.authapp.controller;

import com.auth.authapp.service.AuthService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.auth.authapp.dto.UpdateRequest;
import com.auth.authapp.model.User;
import com.auth.authapp.repository.UserRepository;

import java.util.HashMap;
import java.util.Map;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private final AuthService authService;
    private final UserRepository userRepository;

    UserController(AuthService authService, UserRepository userRepository) {
        this.authService = authService;
        this.userRepository = userRepository;
    }

    @GetMapping("/profile")
    public Map<String, Object> profile(Authentication authentication) {
        String email = authentication.getName();

        User user = userRepository.findByEmail(email).orElseThrow();

        Map<String, Object> response = new HashMap<>();
        response.put("email", user.getEmail());
        response.put("role", user.getRole().name());
        response.put("id", user.getId());

        return response;
    }

    @PutMapping("/update")
    public String update(Authentication authentication, @RequestBody UpdateRequest updateRequest) {
        String email = authentication.getName();
        return authService.updateProfile(email, updateRequest);
    }

    @DeleteMapping("/delete")
    public String delete(Authentication authentication) {
        String email = authentication.getName();
        return authService.deleteUser(email);
    }
}

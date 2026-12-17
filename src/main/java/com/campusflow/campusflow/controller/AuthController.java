
package com.campusflow.campusflow.controller;

import com.campusflow.campusflow.dto.LoginRequestDTO;
import com.campusflow.campusflow.dto.RegisterRequestDTO;
import com.campusflow.campusflow.entity.User;
import com.campusflow.campusflow.service.UserService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    // Register user
    @PostMapping("/register")
    public ResponseEntity<String> registerUser(
            @Valid @RequestBody RegisterRequestDTO request) {

        User user = userService.registerUser(
                request.getUsername(),
                request.getEmail(),
                request.getPassword()
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("User registered successfully. ID: " + user.getId());
    }

    // Login user and return JWT token
    @PostMapping("/login")
    public ResponseEntity<String> loginUser(
            @Valid @RequestBody LoginRequestDTO request) {

        String token = userService.loginUser(
                request.getUsername(),
                request.getPassword()
        );

        return ResponseEntity.ok(token);
    }
}

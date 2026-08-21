package com.yashshree.payflow.controller;

import com.yashshree.payflow.dto.LoginRequestDTO;
import com.yashshree.payflow.dto.LoginResponseDTO;
import com.yashshree.payflow.dto.UserRequestDTO;
import com.yashshree.payflow.dto.UserResponseDTO;
import com.yashshree.payflow.entity.User;
import com.yashshree.payflow.service.JwtService;
import com.yashshree.payflow.service.UserService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserService userService;

    public AuthController(
            AuthenticationManager authenticationManager,
            JwtService jwtService,
            UserService userService) {

        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.userService = userService;
    }

    // ==========================================
    // USER REGISTRATION
    // ==========================================
    @PostMapping("/register")
    public ResponseEntity<UserResponseDTO> register(
            @Valid @RequestBody UserRequestDTO request) {

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(request.getPassword())
                .role("USER")
                .build();

        User savedUser = userService.saveUser(user);

        UserResponseDTO response = UserResponseDTO.builder()
                .id(savedUser.getId())
                .name(savedUser.getName())
                .email(savedUser.getEmail())
                .role(savedUser.getRole())
                .build();

        return ResponseEntity.ok(response);
    }

    // ==========================================
    // LOGIN
    // ==========================================
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(
            @Valid @RequestBody LoginRequestDTO request) {

        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                request.getEmail(),
                                request.getPassword()
                        )
                );

        String token = jwtService.generateToken(authentication);

        String role = authentication.getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .findFirst()
                .orElse("ROLE_USER");

        LoginResponseDTO response =
                LoginResponseDTO.builder()
                        .message("Login successful")
                        .token(token)
                        .email(authentication.getName())
                        .role(role)
                        .build();

        return ResponseEntity.ok(response);
    }
}
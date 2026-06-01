package com.example.ordertracker.controller;

import com.example.ordertracker.dto.LoginRequest;
import com.example.ordertracker.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final JwtUtil jwtUtil;

    public AuthController(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest request) {
        if ("admin".equals(request.username()) && "password123".equals(request.password())) {
            String token = jwtUtil.generateToken(request.username());
            return ResponseEntity.ok(token);
        }
        return ResponseEntity.status(401).body("Yanlış istifadəçi adı və ya şifrə!");
    }
}
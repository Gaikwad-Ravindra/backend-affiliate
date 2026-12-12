package com.affiliate.backend.controller;

import com.affiliate.backend.dto.LoginRequest;
import com.affiliate.backend.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    // POST /api/auth/login -> {"token": "..."}
    @PostMapping("/login")
    public Map<String, String> login(@Valid @RequestBody LoginRequest req) {
        return Map.of("token", service.login(req));
    }
}
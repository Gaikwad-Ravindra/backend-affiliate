package com.affiliate.backend.service;

import com.affiliate.backend.dto.LoginRequest;
import com.affiliate.backend.exception.UnauthorizedException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final String adminUsername;
    private final String adminPasswordHash;
    private final PasswordEncoder encoder;
    private final JwtService jwtService;

    public AuthService(@Value("${admin.username}") String adminUsername,
                       @Value("${admin.password}") String adminPassword,
                       PasswordEncoder encoder,
                       JwtService jwtService) {
        this.adminUsername = adminUsername;
        this.adminPasswordHash = encoder.encode(adminPassword);   // password hash karun thevto
        this.encoder = encoder;
        this.jwtService = jwtService;
    }

    public String login(LoginRequest req) {
        boolean ok = adminUsername.equals(req.getUsername())
                && encoder.matches(req.getPassword(), adminPasswordHash);

        if (!ok) {
            // Konta chuk (username ki password) te sangu nako
            throw new UnauthorizedException("Invalid username or password");
        }
        return jwtService.generateToken(adminUsername);
    }
}
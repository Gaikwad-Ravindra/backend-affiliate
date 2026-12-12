package com.affiliate.backend.service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Service
public class JwtService {

    private final SecretKey key;       // sign karnyasathi gupt chavi
    private final long expirationMs;   // token kiti vel chalnar

    public JwtService(@Value("${jwt.secret}") String secret,
                      @Value("${jwt.expiration-ms}") long expirationMs) {
        // secret text cha key banvto (min 32 characters pahije)
        this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.expirationMs = expirationMs;
    }

    // Login barobar zala tar token banav
    public String generateToken(String username) {
        Date now = new Date();
        return Jwts.builder()
                .subject(username)                                   // token konacha
                .issuedAt(now)                                       // kevha banla
                .expiration(new Date(now.getTime() + expirationMs))  // kevha sampto
                .signWith(key)                                       // secret ne sign
                .compact();                                          // string madhe convert
    }

    // Token barobar ahe ka check kar, barobar asel tar username de
    // Token chuk/badalela/expire asel tar exception yeto
    public String extractUsername(String token) {
        return Jwts.parser()
                .verifyWith(key)          // same secret ne check
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }
}
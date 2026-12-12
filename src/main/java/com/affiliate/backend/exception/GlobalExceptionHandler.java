package com.affiliate.backend.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;
@RestControllerAdvice   // sarv controllers madhle errors ithe yetat
public class GlobalExceptionHandler {

    // Jar ResourceNotFoundException aala -> 404 status + message pathav
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String, String>> notFound(ResourceNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)         // 404
                .body(Map.of("error", e.getMessage()));            // {"error": "..."}
    }

    // Jar IllegalArgumentException aala (udaharan duplicate slug) -> 400 status
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> badRequest(IllegalArgumentException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)       // 400
                .body(Map.of("error", e.getMessage()));
    }
    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<Map<String, String>> unauthorized(UnauthorizedException e) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)      // 401
                .body(Map.of("error", e.getMessage()));
    }
}
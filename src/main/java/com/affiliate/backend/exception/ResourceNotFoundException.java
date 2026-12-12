package com.affiliate.backend.exception;

// RuntimeException: Java cha error type. Apn tyala apla naav dila.
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);   // message "Category not found" ithe save hoto
    }
}
package com.example.demo.Exceptions;

// We extend RuntimeException so we don't have to add "throws" to every method signature
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
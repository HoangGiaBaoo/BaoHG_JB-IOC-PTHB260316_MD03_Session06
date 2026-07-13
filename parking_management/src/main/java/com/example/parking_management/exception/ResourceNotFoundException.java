package com.example.parking_management.exception;

/**
 * Ném ra khi không tìm thấy tài nguyên (Vehicle, Zone, Ticket...).
 */
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}

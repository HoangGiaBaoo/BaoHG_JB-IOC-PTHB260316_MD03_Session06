package com.example.parking_management.dto;

/**
 * Wrapper chuẩn cho mọi response trả về client.
 */
public record ApiResponse<T>(
        Boolean success,
        String message,
        T data
) {
}

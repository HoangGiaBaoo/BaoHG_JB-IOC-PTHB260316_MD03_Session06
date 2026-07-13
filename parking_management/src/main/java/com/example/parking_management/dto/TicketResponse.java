package com.example.parking_management.dto;

import java.time.LocalDateTime;

/**
 * DTO trả về chi tiết một vé gửi xe.
 */
public record TicketResponse(
        Long id,
        String licensePlate,
        String zoneName,
        LocalDateTime checkInTime,
        LocalDateTime checkOutTime
) {
}

package com.example.parking_management.dto;

import java.time.LocalDateTime;

/**
 * DTO tinh gọn cho danh sách vé (dùng DTO Projection - Constructor Expression).
 */
public record TicketSummaryResponse(
        Long id,
        String licensePlate,
        String zoneName,
        LocalDateTime checkInTime,
        LocalDateTime checkOutTime
) {
}

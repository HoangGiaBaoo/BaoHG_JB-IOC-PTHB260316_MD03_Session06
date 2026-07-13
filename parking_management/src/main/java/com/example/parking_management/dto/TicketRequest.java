package com.example.parking_management.dto;

/**
 * DTO nhận yêu cầu check-in: xe nào vào khu vực nào.
 */
public record TicketRequest(
        Long vehicleId,
        Long zoneId
) {
}

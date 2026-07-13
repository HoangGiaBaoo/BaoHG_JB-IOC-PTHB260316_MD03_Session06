package com.example.parking_management.dto;

import com.example.parking_management.entity.VehicleType;

/**
 * DTO nhận dữ liệu tạo mới phương tiện từ client.
 */
public record VehicleCreateRequest(
        String licensePlate,
        String color,
        VehicleType type
) {
}

package com.example.parking_management.dto;

import com.example.parking_management.entity.VehicleType;

/**
 * DTO trả về thông tin phương tiện (dùng cho DTO Projection trong query).
 */
public record VehicleResponse(
        Long id,
        String licensePlate,
        String color,
        VehicleType vehicleType
) {
}

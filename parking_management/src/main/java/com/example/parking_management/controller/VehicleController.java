package com.example.parking_management.controller;

import com.example.parking_management.dto.ApiResponse;
import com.example.parking_management.dto.PageResponse;
import com.example.parking_management.dto.VehicleCreateRequest;
import com.example.parking_management.dto.VehicleResponse;
import com.example.parking_management.service.VehicleService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/vehicles")
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @PostMapping
    public ApiResponse<VehicleResponse> createVehicle(@RequestBody VehicleCreateRequest request) {
        VehicleResponse data = vehicleService.createVehicle(request);
        return new ApiResponse<>(true, "Tạo phương tiện thành công", data);
    }

    @GetMapping
    public ApiResponse<PageResponse<VehicleResponse>> getVehicles(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortBy,
            @RequestParam(required = false) String direction,
            @RequestParam(required = false) String keyword) {

        PageResponse<VehicleResponse> data =
                vehicleService.getPagedVehicles(page, size, sortBy, direction, keyword);
        return new ApiResponse<>(true, "Lấy danh sách phương tiện thành công", data);
    }
}

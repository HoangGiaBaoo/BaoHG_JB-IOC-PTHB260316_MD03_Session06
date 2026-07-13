package com.example.parking_management.controller;

import com.example.parking_management.dto.ApiResponse;
import com.example.parking_management.dto.TicketRequest;
import com.example.parking_management.dto.TicketResponse;
import com.example.parking_management.dto.TicketSummaryResponse;
import com.example.parking_management.service.ParkingService;
import com.example.parking_management.service.TicketService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tickets")
public class TicketController {

    private final ParkingService parkingService;
    private final TicketService ticketService;

    public TicketController(ParkingService parkingService, TicketService ticketService) {
        this.parkingService = parkingService;
        this.ticketService = ticketService;
    }

    // Bài 3: xe vào bãi.
    @PostMapping("/check-in")
    public ApiResponse<TicketResponse> checkIn(@RequestBody TicketRequest request) {
        TicketResponse data = parkingService.checkIn(request);
        return new ApiResponse<>(true, "Xe vào bãi thành công", data);
    }

    // Bài 3: xe ra bãi.
    @PutMapping("/check-out/{vehicleId}")
    public ApiResponse<TicketResponse> checkOut(@PathVariable Long vehicleId) {
        TicketResponse data = parkingService.checkOut(vehicleId);
        return new ApiResponse<>(true, "Xe ra bãi thành công", data);
    }

    // Bài 4: danh sách vé tinh gọn trong ngày (DTO Projection).
    @GetMapping("/summary")
    public ApiResponse<List<TicketSummaryResponse>> getTodaySummaries() {
        List<TicketSummaryResponse> data = ticketService.getTodaySummaries();
        return new ApiResponse<>(true, "Lấy danh sách vé trong ngày thành công", data);
    }
}

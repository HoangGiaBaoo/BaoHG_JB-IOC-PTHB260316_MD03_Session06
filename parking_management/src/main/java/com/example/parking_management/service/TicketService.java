package com.example.parking_management.service;

import com.example.parking_management.dto.TicketSummaryResponse;
import com.example.parking_management.repository.ParkingTicketRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TicketService {

    private final ParkingTicketRepository parkingTicketRepository;

    public TicketService(ParkingTicketRepository parkingTicketRepository) {
        this.parkingTicketRepository = parkingTicketRepository;
    }

    /**
     * Lấy danh sách vé tinh gọn của ngày hiện tại (không phân trang).
     */
    @Transactional(readOnly = true)
    public List<TicketSummaryResponse> getTodaySummaries() {
        return parkingTicketRepository.findTodaySummaries();
    }
}

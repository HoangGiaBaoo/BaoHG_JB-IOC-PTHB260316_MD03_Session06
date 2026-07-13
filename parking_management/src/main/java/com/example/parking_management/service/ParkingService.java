package com.example.parking_management.service;

import com.example.parking_management.dto.TicketRequest;
import com.example.parking_management.dto.TicketResponse;
import com.example.parking_management.entity.ParkingTicket;
import com.example.parking_management.entity.Vehicle;
import com.example.parking_management.entity.Zone;
import com.example.parking_management.exception.ResourceNotFoundException;
import com.example.parking_management.repository.ParkingTicketRepository;
import com.example.parking_management.repository.VehicleRepository;
import com.example.parking_management.repository.ZoneRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class ParkingService {

    private final VehicleRepository vehicleRepository;
    private final ZoneRepository zoneRepository;
    private final ParkingTicketRepository parkingTicketRepository;

    public ParkingService(VehicleRepository vehicleRepository,
                          ZoneRepository zoneRepository,
                          ParkingTicketRepository parkingTicketRepository) {
        this.vehicleRepository = vehicleRepository;
        this.zoneRepository = zoneRepository;
        this.parkingTicketRepository = parkingTicketRepository;
    }

    /**
     * Nghiệp vụ xe VÀO bãi.
     * Cập nhật nhiều bảng (parking_tickets + zones) nên bọc trong 1 transaction.
     */
    @Transactional
    public TicketResponse checkIn(TicketRequest req) {
        Vehicle vehicle = vehicleRepository.findById(req.vehicleId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Không tìm thấy phương tiện với id = " + req.vehicleId()));

        Zone zone = zoneRepository.findById(req.zoneId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Không tìm thấy khu vực với id = " + req.zoneId()));

        // Kiểm tra khu vực còn chỗ trống.
        if (zone.getOccupiedSpots() >= zone.getCapacity()) {
            throw new IllegalStateException("Khu vực '" + zone.getName() + "' đã hết chỗ.");
        }

        // Tạo vé mới.
        ParkingTicket ticket = new ParkingTicket(LocalDateTime.now(), vehicle, zone);

        // Cập nhật số chỗ đã dùng của khu vực.
        zone.setOccupiedSpots(zone.getOccupiedSpots() + 1);

        parkingTicketRepository.save(ticket);
        zoneRepository.save(zone);

        return toResponse(ticket);
    }

    /**
     * Nghiệp vụ xe RA bãi.
     */
    @Transactional
    public TicketResponse checkOut(Long vehicleId) {
        // Vé gần nhất còn mở (chưa check-out) của xe này.
        ParkingTicket ticket = parkingTicketRepository
                .findFirstByVehicleIdAndCheckOutTimeIsNullOrderByCheckInTimeDesc(vehicleId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Xe id = " + vehicleId + " hiện không có vé đang mở trong bãi."));

        ticket.setCheckOutTime(LocalDateTime.now());

        // Trả lại chỗ trống cho khu vực (không cho âm).
        Zone zone = ticket.getZone();
        zone.setOccupiedSpots(Math.max(0, zone.getOccupiedSpots() - 1));

        parkingTicketRepository.save(ticket);
        zoneRepository.save(zone);

        return toResponse(ticket);
    }

    private TicketResponse toResponse(ParkingTicket ticket) {
        return new TicketResponse(
                ticket.getId(),
                ticket.getVehicle().getLicensePlate(),
                ticket.getZone().getName(),
                ticket.getCheckInTime(),
                ticket.getCheckOutTime()
        );
    }
}

package com.example.parking_management.repository;

import com.example.parking_management.dto.TicketSummaryResponse;
import com.example.parking_management.entity.ParkingTicket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface ParkingTicketRepository extends JpaRepository<ParkingTicket, Long> {

    /**
     * Tìm vé gần nhất của một xe mà chưa check-out (xe đang còn trong bãi).
     */
    Optional<ParkingTicket> findFirstByVehicleIdAndCheckOutTimeIsNullOrderByCheckInTimeDesc(Long vehicleId);

    /**
     * DTO Projection: lấy danh sách vé tinh gọn của NGÀY HIỆN TẠI.
     * Dùng constructor expression + implicit join sang vehicle/zone để tránh N+1,
     * chỉ SELECT đúng các cột cần thiết.
     */
    @Query("SELECT new com.example.parking_management.dto.TicketSummaryResponse(" +
            "t.id, t.vehicle.licensePlate, t.zone.name, t.checkInTime, t.checkOutTime) " +
            "FROM ParkingTicket t " +
            "WHERE CAST(t.checkInTime AS date) = CURRENT_DATE " +
            "ORDER BY t.checkInTime DESC")
    List<TicketSummaryResponse> findTodaySummaries();
}

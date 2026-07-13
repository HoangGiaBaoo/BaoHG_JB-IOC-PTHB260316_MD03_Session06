package com.example.parking_management.repository;

import com.example.parking_management.dto.VehicleResponse;
import com.example.parking_management.entity.Vehicle;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    /**
     * Lấy danh sách xe có phân trang, lọc theo biển số.
     * - DTO Projection: dùng constructor expression để map thẳng ra {@link VehicleResponse}.
     * - Kỹ thuật ":keyword IS NULL OR ...": nếu keyword null thì bỏ qua điều kiện lọc.
     */
    @Query(
            value = "SELECT new com.example.parking_management.dto.VehicleResponse(" +
                    "v.id, v.licensePlate, v.color, v.type) " +
                    "FROM Vehicle v " +
                    "WHERE CAST(:keyword AS string) IS NULL " +
                    "   OR LOWER(v.licensePlate) LIKE LOWER(CONCAT('%', CAST(:keyword AS string), '%'))",
            countQuery = "SELECT COUNT(v) FROM Vehicle v " +
                    "WHERE CAST(:keyword AS string) IS NULL " +
                    "   OR LOWER(v.licensePlate) LIKE LOWER(CONCAT('%', CAST(:keyword AS string), '%'))"
    )
    Page<VehicleResponse> findAllByKeyword(@Param("keyword") String keyword, Pageable pageable);
}

package com.example.parking_management.service;

import com.example.parking_management.dto.PageResponse;
import com.example.parking_management.dto.VehicleCreateRequest;
import com.example.parking_management.dto.VehicleResponse;
import com.example.parking_management.entity.Vehicle;
import com.example.parking_management.repository.VehicleRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    /**
     * Tạo mới một phương tiện.
     */
    public VehicleResponse createVehicle(VehicleCreateRequest request) {
        Vehicle vehicle = new Vehicle(request.licensePlate(), request.color(), request.type());
        Vehicle saved = vehicleRepository.save(vehicle);
        return new VehicleResponse(saved.getId(), saved.getLicensePlate(),
                saved.getColor(), saved.getType());
    }

    /**
     * Lấy danh sách xe có phân trang, sắp xếp và lọc theo từ khóa.
     */
    public PageResponse<VehicleResponse> getPagedVehicles(int page, int size,
                                                          String sortBy, String direction,
                                                          String keyword) {
        // Xử lý an toàn tham số phân trang.
        if (page < 0) {
            page = 0;
        }
        if (size <= 0) {
            size = 10;
        }

        // Chỉ sắp xếp khi có ĐỦ cả sortBy và direction, ngược lại để unsorted.
        Sort sort = Sort.unsorted();
        if (sortBy != null && !sortBy.isBlank()
                && direction != null && !direction.isBlank()) {
            Sort.Direction dir = Sort.Direction.fromString(direction);
            sort = Sort.by(dir, sortBy);
        }

        Pageable pageable = PageRequest.of(page, size, sort);

        // Chuẩn hóa keyword: rỗng -> null để kích hoạt nhánh ":keyword IS NULL".
        String normalizedKeyword = (keyword == null || keyword.isBlank()) ? null : keyword.trim();

        Page<VehicleResponse> result = vehicleRepository.findAllByKeyword(normalizedKeyword, pageable);

        return new PageResponse<>(
                result.getContent(),
                result.getNumber(),
                result.getSize(),
                result.getTotalElements(),
                result.getTotalPages(),
                result.isLast()
        );
    }
}

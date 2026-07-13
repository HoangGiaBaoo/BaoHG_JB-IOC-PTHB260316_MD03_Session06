package com.example.parking_management.dto;

import java.util.List;

/**
 * Wrapper cho dữ liệu đã phân trang.
 */
public record PageResponse<T>(
        List<T> items,
        Integer page,
        Integer size,
        Long totalItems,
        Integer totalPages,
        Boolean isLast
) {
}

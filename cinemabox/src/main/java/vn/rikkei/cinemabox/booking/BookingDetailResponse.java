package vn.rikkei.cinemabox.booking;

import java.time.LocalDateTime;

public record BookingDetailResponse(
        Long id,
        String customerName,
        String movieTitle,
        LocalDateTime startTime,
        Integer quantity,
        Long totalAmount,
        String status) {
}
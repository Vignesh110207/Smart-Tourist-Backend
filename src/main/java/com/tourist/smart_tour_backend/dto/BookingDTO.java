package com.tourist.smart_tour_backend.dto;

import com.tourist.smart_tour_backend.entity.Booking;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class BookingDTO {

    @Data
    public static class Request {
        @NotNull(message = "Package ID is required")
        private Long packageId;

        private Long guideId;

        @NotNull(message = "Tour date is required")
        @Future(message = "Tour date must be in the future")
        private LocalDate tourDate;

        @NotNull(message = "Number of persons is required")
        @Min(value = 1, message = "At least 1 person required")
        private Integer numberOfPersons;

        private String specialRequests;
    }

    @Data
    public static class Response {
        private Long id;
        private String bookingReference;
        private Long userId;
        private String userName;
        private Long packageId;
        private String packageTitle;
        private Long guideId;
        private String guideName;
        private LocalDate tourDate;
        private Integer numberOfPersons;
        private BigDecimal totalAmount;
        private Booking.BookingStatus status;
        private Booking.PaymentStatus paymentStatus;
        private String specialRequests;
        private LocalDateTime createdAt;
    }
}

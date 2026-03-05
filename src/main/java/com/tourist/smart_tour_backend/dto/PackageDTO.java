package com.tourist.smart_tour_backend.dto;

import com.tourist.smart_tour_backend.entity.TourPackage;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PackageDTO {

    @Data
    public static class Request {
        @NotBlank(message = "Title is required")
        private String title;

        private String description;

        @NotNull(message = "Price is required")
        @Positive(message = "Price must be positive")
        private BigDecimal price;

        private Integer durationDays;
        private Integer maxCapacity;
        private Integer availableSlots;
        private String imageUrl;
        private String itinerary;
        private String includes;
        private String excludes;
        private TourPackage.DifficultyLevel difficultyLevel;

        @NotNull(message = "Destination is required")
        private Long destinationId;
    }

    @Data
    public static class Response {
        private Long id;
        private String title;
        private String description;
        private BigDecimal price;
        private Integer durationDays;
        private Integer maxCapacity;
        private Integer availableSlots;
        private String imageUrl;
        private String itinerary;
        private String includes;
        private String excludes;
        private TourPackage.DifficultyLevel difficultyLevel;
        private boolean active;
        private Long destinationId;
        private String destinationName;
        private String destinationLocation;
        private LocalDateTime createdAt;
    }
}

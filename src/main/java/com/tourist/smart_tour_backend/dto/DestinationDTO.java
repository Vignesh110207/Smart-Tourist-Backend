package com.tourist.smart_tour_backend.dto;

import com.tourist.smart_tour_backend.entity.Destination;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDateTime;

public class DestinationDTO {

    @Data
    public static class Request {
        @NotBlank(message = "Name is required")
        private String name;

        private String description;

        @NotBlank(message = "Location is required")
        private String location;

        private Double latitude;
        private Double longitude;

        @NotNull(message = "Category is required")
        private Destination.Category category;

        private String imageUrl;
        private String country;
        private String state;
        private String bestTimeToVisit;
        private String entryFee;
    }

    @Data
    public static class Response {
        private Long id;
        private String name;
        private String description;
        private String location;
        private Double latitude;
        private Double longitude;
        private Destination.Category category;
        private String imageUrl;
        private String country;
        private String state;
        private Double averageRating;
        private Integer totalReviews;
        private boolean active;
        private String bestTimeToVisit;
        private String entryFee;
        private LocalDateTime createdAt;
    }
}

package com.tourist.smart_tour_backend.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.time.LocalDateTime;

public class GuideDTO {

    @Data
    public static class Request {
        @NotBlank(message = "Name is required")
        private String name;

        private String email;
        private String phone;
        private String bio;
        private String languages;
        private Integer experienceYears;
        private Long userId;
    }

    @Data
    public static class Response {
        private Long id;
        private String name;
        private String email;
        private String phone;
        private String profileImage;
        private String bio;
        private String languages;
        private Integer experienceYears;
        private Double averageRating;
        private boolean available;
        private LocalDateTime createdAt;
    }
}

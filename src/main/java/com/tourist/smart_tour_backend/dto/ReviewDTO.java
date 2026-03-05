package com.tourist.smart_tour_backend.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.time.LocalDateTime;

public class ReviewDTO {

    @Data
    public static class Request {
        @NotNull(message = "Destination ID is required")
        private Long destinationId;

        @NotNull(message = "Rating is required")
        @Min(value = 1, message = "Rating must be at least 1")
        @Max(value = 5, message = "Rating must be at most 5")
        private Integer rating;

        @Size(max = 2000, message = "Comment too long")
        private String comment;
    }

    @Data
    public static class Response {
        private Long id;
        private Long userId;
        private String userName;
        private Long destinationId;
        private String destinationName;
        private Integer rating;
        private String comment;
        private LocalDateTime createdAt;
    }
}

package com.tourist.smart_tour_backend.controller;

import com.tourist.smart_tour_backend.dto.ReviewDTO;
import com.tourist.smart_tour_backend.service.ReviewService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    @Autowired private ReviewService reviewService;

    @PostMapping
    public ResponseEntity<ReviewDTO.Response> create(@Valid @RequestBody ReviewDTO.Request request,
                                                      @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(reviewService.create(request, userDetails.getUsername()));
    }

    @GetMapping("/destination/{destinationId}")
    public ResponseEntity<Page<ReviewDTO.Response>> getByDestination(
            @PathVariable Long destinationId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(reviewService.getByDestination(destinationId,
                PageRequest.of(page, size, Sort.by("createdAt").descending())));
    }
}

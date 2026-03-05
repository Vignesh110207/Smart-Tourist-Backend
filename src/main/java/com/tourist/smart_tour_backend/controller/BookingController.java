package com.tourist.smart_tour_backend.controller;

import com.tourist.smart_tour_backend.dto.BookingDTO;
import com.tourist.smart_tour_backend.entity.Booking;
import com.tourist.smart_tour_backend.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    @Autowired private BookingService bookingService;

    @PostMapping
    public ResponseEntity<BookingDTO.Response> create(@Valid @RequestBody BookingDTO.Request request,
                                                       @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(bookingService.create(request, userDetails.getUsername()));
    }

    @GetMapping("/my")
    public ResponseEntity<Page<BookingDTO.Response>> getMyBookings(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(bookingService.getUserBookings(userDetails.getUsername(),
                PageRequest.of(page, size, Sort.by("createdAt").descending())));
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Page<BookingDTO.Response>> getAllBookings(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(bookingService.getAllBookings(PageRequest.of(page, size)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookingDTO.Response> getById(@PathVariable Long id) {
        return ResponseEntity.ok(bookingService.getById(id));
    }

    @PutMapping("/{id}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<BookingDTO.Response> updateStatus(@PathVariable Long id,
                                                             @RequestParam Booking.BookingStatus status) {
        return ResponseEntity.ok(bookingService.updateStatus(id, status));
    }

    @PutMapping("/{id}/cancel")
    public ResponseEntity<BookingDTO.Response> cancelBooking(@PathVariable Long id,
                                                              @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(bookingService.cancelBooking(id, userDetails.getUsername()));
    }
}

package com.tourist.smart_tour_backend.controller;

import com.tourist.smart_tour_backend.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    @Autowired private com.tourist.smart_tour_backend.repository.UserRepository userRepository;
    @Autowired private com.tourist.smart_tour_backend.repository.DestinationRepository destinationRepository;
    @Autowired private com.tourist.smart_tour_backend.repository.TourPackageRepository packageRepository;
    @Autowired private com.tourist.smart_tour_backend.repository.BookingRepository bookingRepository;
    @Autowired private com.tourist.smart_tour_backend.repository.GuideRepository guideRepository;

    @GetMapping("/dashboard")
    public ResponseEntity<Map<String, Object>> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalUsers", userRepository.count());
        stats.put("totalDestinations", destinationRepository.count());
        stats.put("totalPackages", packageRepository.count());
        stats.put("totalBookings", bookingRepository.count());
        stats.put("confirmedBookings", bookingRepository.countConfirmedBookings());
        stats.put("totalRevenue", bookingRepository.totalRevenue());
        stats.put("totalGuides", guideRepository.count());
        return ResponseEntity.ok(stats);
    }
}

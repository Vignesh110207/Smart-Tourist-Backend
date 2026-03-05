package com.tourist.smart_tour_backend.controller;

import com.tourist.smart_tour_backend.dto.GuideDTO;
import com.tourist.smart_tour_backend.service.GuideService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/guides")
public class GuideController {

    @Autowired private GuideService guideService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<GuideDTO.Response> create(@Valid @RequestBody GuideDTO.Request request) {
        return ResponseEntity.ok(guideService.create(request));
    }

    @GetMapping
    public ResponseEntity<List<GuideDTO.Response>> getAll() {
        return ResponseEntity.ok(guideService.getAll());
    }

    @GetMapping("/available")
    public ResponseEntity<List<GuideDTO.Response>> getAvailable() {
        return ResponseEntity.ok(guideService.getAvailable());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GuideDTO.Response> getById(@PathVariable Long id) {
        return ResponseEntity.ok(guideService.getById(id));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<GuideDTO.Response> update(@PathVariable Long id,
                                                     @Valid @RequestBody GuideDTO.Request request) {
        return ResponseEntity.ok(guideService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        guideService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

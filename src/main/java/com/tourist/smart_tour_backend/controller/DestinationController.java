package com.tourist.smart_tour_backend.controller;

import com.tourist.smart_tour_backend.dto.DestinationDTO;
import com.tourist.smart_tour_backend.entity.Destination;
import com.tourist.smart_tour_backend.service.DestinationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/destinations")
public class DestinationController {

    @Autowired private DestinationService destinationService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<DestinationDTO.Response> create(@Valid @RequestBody DestinationDTO.Request request) {
        return ResponseEntity.ok(destinationService.create(request));
    }

    @GetMapping
    public ResponseEntity<Page<DestinationDTO.Response>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) Destination.Category category,
            @RequestParam(required = false) String search) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        if (search != null && !search.isEmpty()) {
            return ResponseEntity.ok(destinationService.search(search, pageable));
        }
        if (category != null) {
            return ResponseEntity.ok(destinationService.getByCategory(category, pageable));
        }
        return ResponseEntity.ok(destinationService.getAll(pageable));
    }

    @GetMapping("/featured")
    public ResponseEntity<List<DestinationDTO.Response>> getFeatured() {
        return ResponseEntity.ok(destinationService.getFeatured());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DestinationDTO.Response> getById(@PathVariable Long id) {
        return ResponseEntity.ok(destinationService.getById(id));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<DestinationDTO.Response> update(@PathVariable Long id,
                                                          @Valid @RequestBody DestinationDTO.Request request) {
        return ResponseEntity.ok(destinationService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        destinationService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

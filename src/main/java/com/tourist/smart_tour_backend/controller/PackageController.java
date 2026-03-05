package com.tourist.smart_tour_backend.controller;

import com.tourist.smart_tour_backend.dto.PackageDTO;
import com.tourist.smart_tour_backend.service.PackageService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/packages")
public class PackageController {

    @Autowired private PackageService packageService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<PackageDTO.Response> create(@Valid @RequestBody PackageDTO.Request request) {
        return ResponseEntity.ok(packageService.create(request));
    }

    @GetMapping
    public ResponseEntity<Page<PackageDTO.Response>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(packageService.getAll(PageRequest.of(page, size)));
    }

    @GetMapping("/destination/{destinationId}")
    public ResponseEntity<List<PackageDTO.Response>> getByDestination(@PathVariable Long destinationId) {
        return ResponseEntity.ok(packageService.getByDestination(destinationId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PackageDTO.Response> getById(@PathVariable Long id) {
        return ResponseEntity.ok(packageService.getById(id));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<PackageDTO.Response> update(@PathVariable Long id,
                                                       @Valid @RequestBody PackageDTO.Request request) {
        return ResponseEntity.ok(packageService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        packageService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

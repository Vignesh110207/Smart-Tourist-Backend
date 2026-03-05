package com.tourist.smart_tour_backend.service;

import com.tourist.smart_tour_backend.dto.PackageDTO;
import com.tourist.smart_tour_backend.entity.Destination;
import com.tourist.smart_tour_backend.entity.TourPackage;
import com.tourist.smart_tour_backend.exception.ResourceNotFoundException;
import com.tourist.smart_tour_backend.repository.DestinationRepository;
import com.tourist.smart_tour_backend.repository.TourPackageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PackageService {

    @Autowired private TourPackageRepository packageRepository;
    @Autowired private DestinationRepository destinationRepository;

    public PackageDTO.Response create(PackageDTO.Request request) {
        Destination destination = destinationRepository.findById(request.getDestinationId())
                .orElseThrow(() -> new ResourceNotFoundException("Destination not found"));

        TourPackage pkg = TourPackage.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .price(request.getPrice())
                .durationDays(request.getDurationDays())
                .maxCapacity(request.getMaxCapacity())
                .availableSlots(request.getAvailableSlots())
                .imageUrl(request.getImageUrl())
                .itinerary(request.getItinerary())
                .includes(request.getIncludes())
                .excludes(request.getExcludes())
                .difficultyLevel(request.getDifficultyLevel())
                .destination(destination)
                .active(true)
                .build();

        return toResponse(packageRepository.save(pkg));
    }

    public Page<PackageDTO.Response> getAll(Pageable pageable) {
        return packageRepository.findByActiveTrue(pageable).map(this::toResponse);
    }

    public List<PackageDTO.Response> getByDestination(Long destinationId) {
        return packageRepository.findByDestinationIdAndActiveTrue(destinationId)
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    public PackageDTO.Response getById(Long id) {
        return toResponse(findById(id));
    }

    public PackageDTO.Response update(Long id, PackageDTO.Request request) {
        TourPackage pkg = findById(id);
        pkg.setTitle(request.getTitle());
        pkg.setDescription(request.getDescription());
        pkg.setPrice(request.getPrice());
        pkg.setDurationDays(request.getDurationDays());
        pkg.setMaxCapacity(request.getMaxCapacity());
        pkg.setAvailableSlots(request.getAvailableSlots());
        pkg.setItinerary(request.getItinerary());
        pkg.setIncludes(request.getIncludes());
        pkg.setExcludes(request.getExcludes());
        pkg.setDifficultyLevel(request.getDifficultyLevel());
        return toResponse(packageRepository.save(pkg));
    }

    public void delete(Long id) {
        TourPackage pkg = findById(id);
        pkg.setActive(false);
        packageRepository.save(pkg);
    }

    private TourPackage findById(Long id) {
        return packageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Package not found with id: " + id));
    }

    private PackageDTO.Response toResponse(TourPackage p) {
        PackageDTO.Response r = new PackageDTO.Response();
        r.setId(p.getId());
        r.setTitle(p.getTitle());
        r.setDescription(p.getDescription());
        r.setPrice(p.getPrice());
        r.setDurationDays(p.getDurationDays());
        r.setMaxCapacity(p.getMaxCapacity());
        r.setAvailableSlots(p.getAvailableSlots());
        r.setImageUrl(p.getImageUrl());
        r.setItinerary(p.getItinerary());
        r.setIncludes(p.getIncludes());
        r.setExcludes(p.getExcludes());
        r.setDifficultyLevel(p.getDifficultyLevel());
        r.setActive(p.isActive());
        r.setCreatedAt(p.getCreatedAt());
        if (p.getDestination() != null) {
            r.setDestinationId(p.getDestination().getId());
            r.setDestinationName(p.getDestination().getName());
            r.setDestinationLocation(p.getDestination().getLocation());
        }
        return r;
    }
}

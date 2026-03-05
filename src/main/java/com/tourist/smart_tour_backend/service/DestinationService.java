package com.tourist.smart_tour_backend.service;

import com.tourist.smart_tour_backend.dto.DestinationDTO;
import com.tourist.smart_tour_backend.entity.Destination;
import com.tourist.smart_tour_backend.exception.ResourceNotFoundException;
import com.tourist.smart_tour_backend.repository.DestinationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DestinationService {

    @Autowired private DestinationRepository destinationRepository;

    public DestinationDTO.Response create(DestinationDTO.Request request) {
        Destination destination = Destination.builder()
                .name(request.getName())
                .description(request.getDescription())
                .location(request.getLocation())
                .latitude(request.getLatitude())
                .longitude(request.getLongitude())
                .category(request.getCategory())
                .imageUrl(request.getImageUrl())
                .country(request.getCountry())
                .state(request.getState())
                .bestTimeToVisit(request.getBestTimeToVisit())
                .entryFee(request.getEntryFee())
                .active(true)
                .build();
        return toResponse(destinationRepository.save(destination));
    }

    public Page<DestinationDTO.Response> getAll(Pageable pageable) {
        return destinationRepository.findByActiveTrue(pageable).map(this::toResponse);
    }

    public Page<DestinationDTO.Response> getByCategory(Destination.Category category, Pageable pageable) {
        return destinationRepository.findByCategoryAndActiveTrue(category, pageable).map(this::toResponse);
    }

    public Page<DestinationDTO.Response> search(String query, Pageable pageable) {
        return destinationRepository.searchDestinations(query, pageable).map(this::toResponse);
    }

    public List<DestinationDTO.Response> getFeatured() {
        return destinationRepository.findTop6ByActiveTrueOrderByAverageRatingDesc()
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    public DestinationDTO.Response getById(Long id) {
        return toResponse(findById(id));
    }

    public DestinationDTO.Response update(Long id, DestinationDTO.Request request) {
        Destination destination = findById(id);
        destination.setName(request.getName());
        destination.setDescription(request.getDescription());
        destination.setLocation(request.getLocation());
        destination.setLatitude(request.getLatitude());
        destination.setLongitude(request.getLongitude());
        destination.setCategory(request.getCategory());
        destination.setImageUrl(request.getImageUrl());
        destination.setCountry(request.getCountry());
        destination.setState(request.getState());
        destination.setBestTimeToVisit(request.getBestTimeToVisit());
        destination.setEntryFee(request.getEntryFee());
        return toResponse(destinationRepository.save(destination));
    }

    public void delete(Long id) {
        Destination destination = findById(id);
        destination.setActive(false);
        destinationRepository.save(destination);
    }

    private Destination findById(Long id) {
        return destinationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Destination not found with id: " + id));
    }

    private DestinationDTO.Response toResponse(Destination d) {
        DestinationDTO.Response response = new DestinationDTO.Response();
        response.setId(d.getId());
        response.setName(d.getName());
        response.setDescription(d.getDescription());
        response.setLocation(d.getLocation());
        response.setLatitude(d.getLatitude());
        response.setLongitude(d.getLongitude());
        response.setCategory(d.getCategory());
        response.setImageUrl(d.getImageUrl());
        response.setCountry(d.getCountry());
        response.setState(d.getState());
        response.setAverageRating(d.getAverageRating());
        response.setTotalReviews(d.getTotalReviews());
        response.setActive(d.isActive());
        response.setBestTimeToVisit(d.getBestTimeToVisit());
        response.setEntryFee(d.getEntryFee());
        response.setCreatedAt(d.getCreatedAt());
        return response;
    }
}

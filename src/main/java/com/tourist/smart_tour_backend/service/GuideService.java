package com.tourist.smart_tour_backend.service;

import com.tourist.smart_tour_backend.dto.GuideDTO;
import com.tourist.smart_tour_backend.entity.Guide;
import com.tourist.smart_tour_backend.entity.User;
import com.tourist.smart_tour_backend.exception.ResourceNotFoundException;
import com.tourist.smart_tour_backend.repository.GuideRepository;
import com.tourist.smart_tour_backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class GuideService {

    @Autowired private GuideRepository guideRepository;
    @Autowired private UserRepository userRepository;

    public GuideDTO.Response create(GuideDTO.Request request) {
        Guide guide = Guide.builder()
                .name(request.getName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .bio(request.getBio())
                .languages(request.getLanguages())
                .experienceYears(request.getExperienceYears())
                .available(true)
                .active(true)
                .build();

        if (request.getUserId() != null) {
            User user = userRepository.findById(request.getUserId()).orElse(null);
            guide.setUser(user);
        }

        return toResponse(guideRepository.save(guide));
    }

    public List<GuideDTO.Response> getAll() {
        return guideRepository.findByActiveTrue().stream().map(this::toResponse).collect(Collectors.toList());
    }

    public List<GuideDTO.Response> getAvailable() {
        return guideRepository.findByActiveTrueAndAvailableTrue().stream().map(this::toResponse).collect(Collectors.toList());
    }

    public GuideDTO.Response getById(Long id) {
        return toResponse(guideRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Guide not found")));
    }

    public GuideDTO.Response update(Long id, GuideDTO.Request request) {
        Guide guide = guideRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Guide not found"));
        guide.setName(request.getName());
        guide.setEmail(request.getEmail());
        guide.setPhone(request.getPhone());
        guide.setBio(request.getBio());
        guide.setLanguages(request.getLanguages());
        guide.setExperienceYears(request.getExperienceYears());
        return toResponse(guideRepository.save(guide));
    }

    public void delete(Long id) {
        Guide guide = guideRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Guide not found"));
        guide.setActive(false);
        guideRepository.save(guide);
    }

    private GuideDTO.Response toResponse(Guide g) {
        GuideDTO.Response r = new GuideDTO.Response();
        r.setId(g.getId());
        r.setName(g.getName());
        r.setEmail(g.getEmail());
        r.setPhone(g.getPhone());
        r.setProfileImage(g.getProfileImage());
        r.setBio(g.getBio());
        r.setLanguages(g.getLanguages());
        r.setExperienceYears(g.getExperienceYears());
        r.setAverageRating(g.getAverageRating());
        r.setAvailable(g.isAvailable());
        r.setCreatedAt(g.getCreatedAt());
        return r;
    }
}

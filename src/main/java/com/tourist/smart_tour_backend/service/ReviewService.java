package com.tourist.smart_tour_backend.service;

import com.tourist.smart_tour_backend.dto.ReviewDTO;
import com.tourist.smart_tour_backend.entity.Destination;
import com.tourist.smart_tour_backend.entity.Review;
import com.tourist.smart_tour_backend.entity.User;
import com.tourist.smart_tour_backend.exception.BadRequestException;
import com.tourist.smart_tour_backend.exception.ResourceNotFoundException;
import com.tourist.smart_tour_backend.repository.DestinationRepository;
import com.tourist.smart_tour_backend.repository.ReviewRepository;
import com.tourist.smart_tour_backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ReviewService {

    @Autowired private ReviewRepository reviewRepository;
    @Autowired private UserRepository userRepository;
    @Autowired private DestinationRepository destinationRepository;

    @Transactional
    public ReviewDTO.Response create(ReviewDTO.Request request, String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Destination destination = destinationRepository.findById(request.getDestinationId())
                .orElseThrow(() -> new ResourceNotFoundException("Destination not found"));

        if (reviewRepository.existsByUserIdAndDestinationId(user.getId(), destination.getId())) {
            throw new BadRequestException("You have already reviewed this destination");
        }

        Review review = Review.builder()
                .user(user)
                .destination(destination)
                .rating(request.getRating())
                .comment(request.getComment())
                .build();

        Review saved = reviewRepository.save(review);

        // Update destination rating
        Double avgRating = reviewRepository.calculateAverageRating(destination.getId());
        destination.setAverageRating(avgRating != null ? Math.round(avgRating * 10.0) / 10.0 : 0.0);
        destination.setTotalReviews(destination.getTotalReviews() + 1);
        destinationRepository.save(destination);

        return toResponse(saved);
    }

    public Page<ReviewDTO.Response> getByDestination(Long destinationId, Pageable pageable) {
        return reviewRepository.findByDestinationId(destinationId, pageable).map(this::toResponse);
    }

    private ReviewDTO.Response toResponse(Review r) {
        ReviewDTO.Response res = new ReviewDTO.Response();
        res.setId(r.getId());
        res.setRating(r.getRating());
        res.setComment(r.getComment());
        res.setCreatedAt(r.getCreatedAt());
        if (r.getUser() != null) { res.setUserId(r.getUser().getId()); res.setUserName(r.getUser().getName()); }
        if (r.getDestination() != null) { res.setDestinationId(r.getDestination().getId()); res.setDestinationName(r.getDestination().getName()); }
        return res;
    }
}

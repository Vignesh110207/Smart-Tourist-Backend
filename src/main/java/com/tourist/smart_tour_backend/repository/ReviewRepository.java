package com.tourist.smart_tour_backend.repository;

import com.tourist.smart_tour_backend.entity.Review;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
    Page<Review> findByDestinationId(Long destinationId, Pageable pageable);

    @Query("SELECT AVG(r.rating) FROM Review r WHERE r.destination.id = :destinationId")
    Double calculateAverageRating(@Param("destinationId") Long destinationId);

    boolean existsByUserIdAndDestinationId(Long userId, Long destinationId);
}

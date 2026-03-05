package com.tourist.smart_tour_backend.repository;

import com.tourist.smart_tour_backend.entity.Destination;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DestinationRepository extends JpaRepository<Destination, Long> {

    Page<Destination> findByActiveTrue(Pageable pageable);

    Page<Destination> findByCategoryAndActiveTrue(Destination.Category category, Pageable pageable);

    @Query("SELECT d FROM Destination d WHERE d.active = true AND " +
           "(LOWER(d.name) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(d.location) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(d.country) LIKE LOWER(CONCAT('%', :query, '%')))")
    Page<Destination> searchDestinations(@Param("query") String query, Pageable pageable);

    List<Destination> findTop6ByActiveTrueOrderByAverageRatingDesc();
}

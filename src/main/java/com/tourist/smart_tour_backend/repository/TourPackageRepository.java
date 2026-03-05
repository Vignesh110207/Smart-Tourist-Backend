package com.tourist.smart_tour_backend.repository;

import com.tourist.smart_tour_backend.entity.TourPackage;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TourPackageRepository extends JpaRepository<TourPackage, Long> {
    Page<TourPackage> findByActiveTrue(Pageable pageable);
    List<TourPackage> findByDestinationIdAndActiveTrue(Long destinationId);
    Page<TourPackage> findByDestinationIdAndActiveTrue(Long destinationId, Pageable pageable);
}

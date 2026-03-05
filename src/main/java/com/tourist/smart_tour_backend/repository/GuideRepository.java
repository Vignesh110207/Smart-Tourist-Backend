package com.tourist.smart_tour_backend.repository;

import com.tourist.smart_tour_backend.entity.Guide;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface GuideRepository extends JpaRepository<Guide, Long> {
    List<Guide> findByActiveTrueAndAvailableTrue();
    List<Guide> findByActiveTrue();
}

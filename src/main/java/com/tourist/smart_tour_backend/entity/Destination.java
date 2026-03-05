package com.tourist.smart_tour_backend.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "destinations")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
@EntityListeners(AuditingEntityListener.class)
public class Destination {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(length = 2000)
    private String description;

    private String location;

    private Double latitude;
    private Double longitude;

    @Enumerated(EnumType.STRING)
    private Category category;

    private String imageUrl;

    private String country;
    private String state;

    @Column(columnDefinition = "DOUBLE DEFAULT 0.0")
    private Double averageRating = 0.0;

    @Column(columnDefinition = "INT DEFAULT 0")
    private Integer totalReviews = 0;

    @Column(nullable = false)
    private boolean active = true;

    private String bestTimeToVisit;
    private String entryFee;

    @CreatedDate
    private LocalDateTime createdAt;

    @LastModifiedDate
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "destination", cascade = CascadeType.ALL)
    private List<com.tourist.smart_tour_backend.entity.TourPackage> packages;

    @OneToMany(mappedBy = "destination", cascade = CascadeType.ALL)
    private List<Review> reviews;

    public enum Category {
        NATURE, HERITAGE, ADVENTURE, BEACH, MOUNTAIN, CULTURAL, RELIGIOUS, WILDLIFE, URBAN
    }
}

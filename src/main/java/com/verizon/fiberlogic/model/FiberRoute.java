package com.verizon.fiberlogic.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "fiber_routes")
@Data
public class FiberRoute {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String sourceSiteId;

    @Column(nullable = false)
    private String destinationSiteId;

    private Double distanceKm;
    private Integer bandwidthMbps;
    private Double estimatedCost;
    private String routeStatus;

    @Version
    private Long version;

    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt;
}

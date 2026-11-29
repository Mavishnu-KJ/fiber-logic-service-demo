package com.verizon.fiberlogic.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RouteResponse {
    private String routeId;
    private Double distanceKm;
    private Integer bandwidthMbps;
    private Double estimatedCost;
    private String status;
    private String message;
}

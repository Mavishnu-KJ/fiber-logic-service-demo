package com.verizon.fiberlogic.model;

import lombok.Data;

@Data
public class RouteRequest {
    private String sourceSiteId;
    private String destinationSiteId;
    private Integer requiredBandwidthMbps;
    private Boolean requireRedundancy;
}

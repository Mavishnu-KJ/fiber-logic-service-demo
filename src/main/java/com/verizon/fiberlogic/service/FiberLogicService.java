package com.verizon.fiberlogic.service;

import com.verizon.fiberlogic.kafka.RouteEventProducer;
import com.verizon.fiberlogic.model.FiberRoute;
import com.verizon.fiberlogic.model.RouteRequest;
import com.verizon.fiberlogic.model.RouteResponse;
import com.verizon.fiberlogic.repository.FiberRouteRepository;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class FiberLogicService {

    private final FiberRouteRepository routeRepository;
    private final RouteEventProducer producer;

    public FiberLogicService(FiberRouteRepository routeRepository, RouteEventProducer producer) {
        this.routeRepository = routeRepository;
        this.producer = producer;
    }

    @Transactional
    @Retry(name = "routeCalculation")
    public RouteResponse calculateRoute(RouteRequest request) {
        double distance = Math.abs(request.getSourceSiteId().hashCode() - request.getDestinationSiteId().hashCode()) % 80 + 5.0;
        double cost = distance * 125.0;

        if (request.getRequiredBandwidthMbps() != null && request.getRequiredBandwidthMbps() > 5000) {
            cost *= 1.25;
        }
        if (Boolean.TRUE.equals(request.getRequireRedundancy())) {
            cost *= 1.4;
        }

        FiberRoute route = new FiberRoute();
        route.setSourceSiteId(request.getSourceSiteId());
        route.setDestinationSiteId(request.getDestinationSiteId());
        route.setDistanceKm(distance);
        route.setBandwidthMbps(request.getRequiredBandwidthMbps());
        route.setEstimatedCost(cost);
        route.setRouteStatus("CALCULATED");

        FiberRoute saved = routeRepository.save(route);
        producer.publish(request);

        return new RouteResponse(
                "ROUTE-" + saved.getId(),
                distance,
                request.getRequiredBandwidthMbps(),
                cost,
                "CALCULATED",
                "Route calculated, saved with optimistic lock, and Kafka event published"
        );
    }

    @Cacheable(value = "siteMaster", key = "#siteId")
    public String getCachedSiteData(String siteId) {
        return "MasterData for " + siteId;
    }
}

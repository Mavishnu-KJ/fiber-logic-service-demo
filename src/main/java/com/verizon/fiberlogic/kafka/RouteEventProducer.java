package com.verizon.fiberlogic.kafka;

import com.verizon.fiberlogic.model.RouteRequest;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class RouteEventProducer {

    private static final String TOPIC = "fiber-route-calculated";
    private final KafkaTemplate<String, RouteRequest> kafkaTemplate;

    public RouteEventProducer(KafkaTemplate<String, RouteRequest> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish(RouteRequest request) {
        kafkaTemplate.send(TOPIC, request.getSourceSiteId(), request);
    }
}

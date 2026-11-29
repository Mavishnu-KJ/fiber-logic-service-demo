package com.verizon.fiberlogic.kafka;

import com.verizon.fiberlogic.model.RouteRequest;
import com.verizon.fiberlogic.service.FiberLogicService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class SiteAuditConsumer {

    private static final Logger log = LoggerFactory.getLogger(SiteAuditConsumer.class);
    private final FiberLogicService fiberLogicService;

    public SiteAuditConsumer(FiberLogicService fiberLogicService) {
        this.fiberLogicService = fiberLogicService;
    }

    @KafkaListener(topics = "site-audit-completed", groupId = "fiber-logic-group")
    public void onSiteAudit(RouteRequest event) {
        log.info("Consumed site audit event | source={} destination={}", 
                 event.getSourceSiteId(), event.getDestinationSiteId());
        fiberLogicService.calculateRoute(event);
    }
}

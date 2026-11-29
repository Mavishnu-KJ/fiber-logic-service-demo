package com.verizon.fiberlogic.controller;

import com.verizon.fiberlogic.model.RouteRequest;
import com.verizon.fiberlogic.model.RouteResponse;
import com.verizon.fiberlogic.service.FiberLogicService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/fiber")
public class FiberLogicController {

    private final FiberLogicService service;

    public FiberLogicController(FiberLogicService service) {
        this.service = service;
    }

    @PostMapping("/routes")
    public ResponseEntity<RouteResponse> calculate(@RequestBody RouteRequest request) {
        return ResponseEntity.ok(service.calculateRoute(request));
    }

    @GetMapping("/sites/{siteId}")
    public ResponseEntity<String> siteData(@PathVariable String siteId) {
        return ResponseEntity.ok(service.getCachedSiteData(siteId));
    }
}

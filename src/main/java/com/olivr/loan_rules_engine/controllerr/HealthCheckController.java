package com.olivr.loan_rules_engine.controllerr;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.Map;

@RestController
public class HealthCheckController {

    @GetMapping("/health")
    public Map<String, Object> health() {
        return Map.of(
                "status", "UP", "timestamp", Instant.now()
        );
    }

}
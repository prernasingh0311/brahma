package com.sugarfit.brahma.web.controller;

import com.sugarfit.brahma.common.model.dto.response.HealthResponse;
import com.sugarfit.brahma.web.service.HealthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@Tag(name = "Health", description = "Application health check endpoints")
public class HealthController {

    private final HealthService healthService;

    @GetMapping("/health")
    @Operation(summary = "Check application health", description = "Returns the current health status of the application")
    @ApiResponse(responseCode = "200", description = "Application is healthy")
    public ResponseEntity<HealthResponse> health() {
        return ResponseEntity.ok(healthService.getHealth());
    }

    @GetMapping("/health/detailed")
    @Operation(summary = "Detailed health check", description = "Returns detailed health status including dependencies")
    @ApiResponse(responseCode = "200", description = "Detailed health status")
    public ResponseEntity<HealthResponse> detailedHealth() {
        return ResponseEntity.ok(healthService.getDetailedHealth());
    }
}

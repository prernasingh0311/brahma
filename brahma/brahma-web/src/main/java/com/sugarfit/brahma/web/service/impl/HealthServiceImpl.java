package com.sugarfit.brahma.web.service.impl;

import com.sugarfit.brahma.common.constants.AppConstants;
import com.sugarfit.brahma.common.model.dto.response.HealthResponse;
import com.sugarfit.brahma.web.service.HealthService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Slf4j
@Service
public class HealthServiceImpl implements HealthService {

    @Value("${app.name:Brahma Service}")
    private String appName;

    @Value("${app.version:1.0.0}")
    private String appVersion;

    @Override
    public HealthResponse getHealth() {
        log.debug("Performing health check");

        return HealthResponse.builder()
                .status(AppConstants.STATUS_HEALTHY)
                .serviceName(appName)
                .version(appVersion)
                .timestamp(Instant.now())
                .build();
    }

    @Override
    public HealthResponse getDetailedHealth() {
        log.debug("Performing detailed health check");

        return HealthResponse.builder()
                .status(AppConstants.STATUS_HEALTHY)
                .serviceName(appName)
                .version(appVersion)
                .timestamp(Instant.now())
                .build();
    }
}

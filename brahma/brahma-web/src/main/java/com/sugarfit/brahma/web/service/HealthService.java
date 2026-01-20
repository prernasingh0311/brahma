package com.sugarfit.brahma.web.service;

import com.sugarfit.brahma.common.model.dto.response.HealthResponse;

public interface HealthService {

    HealthResponse getHealth();

    HealthResponse getDetailedHealth();
}

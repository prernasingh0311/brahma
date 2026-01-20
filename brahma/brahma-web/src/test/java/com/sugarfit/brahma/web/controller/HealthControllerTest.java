package com.sugarfit.brahma.web.controller;

import com.sugarfit.brahma.common.constants.AppConstants;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Integration tests for the HealthController.
 */
@SpringBootTest
@AutoConfigureMockMvc
class HealthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    @DisplayName("GET /health returns healthy status")
    void health_ReturnsHealthyStatus() throws Exception {
        mockMvc.perform(get("/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(AppConstants.STATUS_HEALTHY))
                .andExpect(jsonPath("$.serviceName").exists())
                .andExpect(jsonPath("$.version").exists())
                .andExpect(jsonPath("$.timestamp").exists());
    }

    @Test
    @DisplayName("GET /health includes X-Request-ID header in response")
    void health_IncludesRequestIdHeader() throws Exception {
        mockMvc.perform(get("/health"))
                .andExpect(status().isOk())
                .andExpect(header().exists(AppConstants.HEADER_REQUEST_ID));
    }

    @Test
    @DisplayName("GET /health respects provided X-Request-ID header")
    void health_RespectsProvidedRequestId() throws Exception {
        String customRequestId = "test-request-id-123";
        
        mockMvc.perform(get("/health")
                        .header(AppConstants.HEADER_REQUEST_ID, customRequestId))
                .andExpect(status().isOk())
                .andExpect(header().string(AppConstants.HEADER_REQUEST_ID, customRequestId));
    }

    @Test
    @DisplayName("GET /health/detailed returns detailed health status")
    void detailedHealth_ReturnsDetailedStatus() throws Exception {
        mockMvc.perform(get("/health/detailed"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(AppConstants.STATUS_HEALTHY));
    }
}

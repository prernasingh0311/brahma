package com.sugarfit.brahma.web.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sugarfit.brahma.common.constants.AppConstants;
import com.sugarfit.brahma.common.model.dto.request.ExampleRequest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Integration tests for the ExampleController.
 */
@SpringBootTest
@AutoConfigureMockMvc
class ExampleControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("POST /example with valid request returns success")
    void processExample_WithValidRequest_ReturnsSuccess() throws Exception {
        ExampleRequest request = ExampleRequest.builder()
                .userId("123")
                .value(42)
                .build();

        mockMvc.perform(post("/example")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(AppConstants.STATUS_SUCCESS))
                .andExpect(jsonPath("$.requestId").exists());
    }

    @Test
    @DisplayName("POST /example with custom request ID returns same ID")
    void processExample_WithCustomRequestId_ReturnsSameId() throws Exception {
        String customRequestId = "custom-uuid-12345";
        ExampleRequest request = ExampleRequest.builder()
                .userId("123")
                .value(42)
                .build();

        mockMvc.perform(post("/example")
                        .header(AppConstants.HEADER_REQUEST_ID, customRequestId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.requestId").value(customRequestId))
                .andExpect(header().string(AppConstants.HEADER_REQUEST_ID, customRequestId));
    }

    @Test
    @DisplayName("POST /example with missing userId returns validation error")
    void processExample_WithMissingUserId_ReturnsBadRequest() throws Exception {
        String requestJson = "{\"value\": 42}";

        mockMvc.perform(post("/example")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(AppConstants.STATUS_FAILURE))
                .andExpect(jsonPath("$.message").value("Validation failed"))
                .andExpect(jsonPath("$.errors").isArray())
                .andExpect(jsonPath("$.errors[0].field").value("userId"));
    }

    @Test
    @DisplayName("POST /example with blank userId returns validation error")
    void processExample_WithBlankUserId_ReturnsBadRequest() throws Exception {
        ExampleRequest request = ExampleRequest.builder()
                .userId("")
                .value(42)
                .build();

        mockMvc.perform(post("/example")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(AppConstants.STATUS_FAILURE));
    }

    @Test
    @DisplayName("POST /example with missing value returns validation error")
    void processExample_WithMissingValue_ReturnsBadRequest() throws Exception {
        String requestJson = "{\"userId\": \"123\"}";

        mockMvc.perform(post("/example")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(AppConstants.STATUS_FAILURE))
                .andExpect(jsonPath("$.errors[0].field").value("value"));
    }

    @Test
    @DisplayName("POST /example with negative value returns validation error")
    void processExample_WithNegativeValue_ReturnsBadRequest() throws Exception {
        ExampleRequest request = ExampleRequest.builder()
                .userId("123")
                .value(-5)
                .build();

        mockMvc.perform(post("/example")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(AppConstants.STATUS_FAILURE));
    }

    @Test
    @DisplayName("POST /example with malformed JSON returns bad request")
    void processExample_WithMalformedJson_ReturnsBadRequest() throws Exception {
        mockMvc.perform(post("/example")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{invalid json}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(AppConstants.STATUS_FAILURE))
                .andExpect(jsonPath("$.message").value("Malformed request body"));
    }

    @Test
    @DisplayName("GET /example with non-existent requestId returns not found")
    void getByRequestId_NotFound_Returns404() throws Exception {
        mockMvc.perform(get("/example/non-existent-id"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(AppConstants.STATUS_FAILURE));
    }
}

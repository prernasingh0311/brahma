package com.sugarfit.brahma.web.controller;

import com.sugarfit.brahma.common.model.dto.request.ExampleRequest;
import com.sugarfit.brahma.common.model.dto.response.ExampleResponse;
import com.sugarfit.brahma.web.service.ExampleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/example")
@RequiredArgsConstructor
@Tag(name = "Example", description = "Example data processing endpoints")
public class ExampleController {

    private final ExampleService exampleService;

    @PostMapping
    @Operation(summary = "Process example data", description = "Accepts user data and processes it, returning a status and request ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Data processed successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request data"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<ExampleResponse> processExample(@Valid @RequestBody ExampleRequest request) {
        log.info("Processing example request for userId: {}", request.getUserId());
        
        ExampleResponse response = exampleService.process(request);
        
        log.info("Successfully processed request for userId: {}, requestId: {}", 
                request.getUserId(), response.getRequestId());
        
        return ResponseEntity.ok(response);
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "Get examples by user ID", description = "Retrieves all examples for a specific user")
    @ApiResponse(responseCode = "200", description = "Examples retrieved successfully")
    public ResponseEntity<List<ExampleResponse>> getByUserId(
            @Parameter(description = "User ID") @PathVariable String userId) {
        log.info("Getting examples for userId: {}", userId);
        return ResponseEntity.ok(exampleService.getByUserId(userId));
    }

    @GetMapping("/{requestId}")
    @Operation(summary = "Get example by request ID", description = "Retrieves an example by its request ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Example found"),
            @ApiResponse(responseCode = "404", description = "Example not found")
    })
    public ResponseEntity<ExampleResponse> getByRequestId(
            @Parameter(description = "Request ID") @PathVariable String requestId) {
        log.info("Getting example by requestId: {}", requestId);
        return ResponseEntity.ok(exampleService.getByRequestId(requestId));
    }
}

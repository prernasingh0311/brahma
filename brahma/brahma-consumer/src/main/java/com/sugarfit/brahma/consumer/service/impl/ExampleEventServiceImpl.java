package com.sugarfit.brahma.consumer.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sugarfit.brahma.common.constants.AppConstants;
import com.sugarfit.brahma.common.dao.ExampleDao;
import com.sugarfit.brahma.common.model.dto.request.ExampleRequest;
import com.sugarfit.brahma.common.model.entity.ExampleEntity;
import com.sugarfit.brahma.consumer.service.ExampleEventService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class ExampleEventServiceImpl implements ExampleEventService {

    private final ExampleDao exampleDao;
    private final ObjectMapper objectMapper;

    @Override
    @Transactional
    public void processEvent(ExampleRequest request) {
        log.info("Processing Kafka event for userId: {}, value: {}", 
                request.getUserId(), request.getValue());

        String requestId = UUID.randomUUID().toString();

        ExampleEntity entity = ExampleEntity.builder()
                .userId(request.getUserId())
                .value(request.getValue())
                .requestId(requestId)
                .status(AppConstants.STATUS_SUCCESS)
                .build();

        ExampleEntity savedEntity = exampleDao.save(entity);
        log.info("Saved entity from Kafka event with id: {}, requestId: {}", 
                savedEntity.getId(), requestId);
    }

    @Override
    @Transactional
    public void processRawMessage(String message) {
        log.info("Processing raw Kafka message");

        try {
            ExampleRequest request = objectMapper.readValue(message, ExampleRequest.class);
            processEvent(request);
        } catch (JsonProcessingException e) {
            log.error("Failed to parse raw message as ExampleRequest: {}", message, e);
            handleUnparseableMessage(message, e);
        }
    }

    private void handleUnparseableMessage(String message, Exception e) {
        log.warn("Storing unparseable message for later analysis");
        log.error("Unparseable message content: {}", message);
    }
}

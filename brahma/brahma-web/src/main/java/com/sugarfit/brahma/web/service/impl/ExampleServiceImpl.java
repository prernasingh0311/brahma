package com.sugarfit.brahma.web.service.impl;

import com.sugarfit.brahma.common.constants.AppConstants;
import com.sugarfit.brahma.common.dao.ExampleDao;
import com.sugarfit.brahma.common.exception.ResourceNotFoundException;
import com.sugarfit.brahma.common.model.dto.request.ExampleRequest;
import com.sugarfit.brahma.common.model.dto.response.ExampleResponse;
import com.sugarfit.brahma.common.model.entity.ExampleEntity;
import com.sugarfit.brahma.common.util.RequestContext;
import com.sugarfit.brahma.web.service.ExampleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class ExampleServiceImpl implements ExampleService {

    private final ExampleDao exampleDao;

    @Override
    @Transactional
    public ExampleResponse process(ExampleRequest request) {
        log.info("Processing example request for userId: {}", request.getUserId());

        String requestId = RequestContext.getRequestId();

        ExampleEntity entity = ExampleEntity.builder()
                .userId(request.getUserId())
                .value(request.getValue())
                .requestId(requestId)
                .status(AppConstants.STATUS_SUCCESS)
                .build();

        ExampleEntity savedEntity = exampleDao.save(entity);
        log.debug("Saved example entity with id: {}", savedEntity.getId());

        return ExampleResponse.builder()
                .status(AppConstants.STATUS_SUCCESS)
                .requestId(requestId)
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ExampleResponse> getByUserId(String userId) {
        log.info("Getting examples for userId: {}", userId);

        List<ExampleEntity> entities = exampleDao.findByUserId(userId);

        return entities.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public ExampleResponse getByRequestId(String requestId) {
        log.info("Getting example by requestId: {}", requestId);

        ExampleEntity entity = exampleDao.findByRequestId(requestId)
                .orElseThrow(() -> new ResourceNotFoundException("Example", requestId));

        return mapToResponse(entity);
    }

    private ExampleResponse mapToResponse(ExampleEntity entity) {
        return ExampleResponse.builder()
                .status(entity.getStatus())
                .requestId(entity.getRequestId())
                .build();
    }
}

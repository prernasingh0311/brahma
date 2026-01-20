package com.sugarfit.brahma.common.dao.impl;

import com.sugarfit.brahma.common.dao.ExampleDao;
import com.sugarfit.brahma.common.model.entity.ExampleEntity;
import com.sugarfit.brahma.common.repository.ExampleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Slf4j
@Component
@RequiredArgsConstructor
public class ExampleDaoImpl implements ExampleDao {

    private final ExampleRepository exampleRepository;

    @Override
    public ExampleEntity save(ExampleEntity entity) {
        log.debug("Saving example entity: {}", entity);
        return exampleRepository.save(entity);
    }

    @Override
    public Optional<ExampleEntity> findById(Long id) {
        log.debug("Finding example by id: {}", id);
        return exampleRepository.findById(id);
    }

    @Override
    public Optional<ExampleEntity> findByRequestId(String requestId) {
        log.debug("Finding example by requestId: {}", requestId);
        return exampleRepository.findByRequestId(requestId);
    }

    @Override
    public List<ExampleEntity> findByUserId(String userId) {
        log.debug("Finding examples by userId: {}", userId);
        return exampleRepository.findByUserId(userId);
    }

    @Override
    public List<ExampleEntity> findByStatus(String status) {
        log.debug("Finding examples by status: {}", status);
        return exampleRepository.findByStatus(status);
    }

    @Override
    public long countByStatus(String status) {
        log.debug("Counting examples by status: {}", status);
        return exampleRepository.countByStatus(status);
    }

    @Override
    public void deleteById(Long id) {
        log.debug("Deleting example by id: {}", id);
        exampleRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        log.debug("Checking existence of example by id: {}", id);
        return exampleRepository.existsById(id);
    }
}

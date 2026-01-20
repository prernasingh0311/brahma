package com.sugarfit.brahma.common.dao;

import com.sugarfit.brahma.common.model.entity.ExampleEntity;

import java.util.List;
import java.util.Optional;

public interface ExampleDao {

    ExampleEntity save(ExampleEntity entity);

    Optional<ExampleEntity> findById(Long id);

    Optional<ExampleEntity> findByRequestId(String requestId);

    List<ExampleEntity> findByUserId(String userId);

    List<ExampleEntity> findByStatus(String status);

    long countByStatus(String status);

    void deleteById(Long id);

    boolean existsById(Long id);
}

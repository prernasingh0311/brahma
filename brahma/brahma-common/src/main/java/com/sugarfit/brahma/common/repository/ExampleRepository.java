package com.sugarfit.brahma.common.repository;

import com.sugarfit.brahma.common.model.entity.ExampleEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ExampleRepository extends JpaRepository<ExampleEntity, Long> {

    Optional<ExampleEntity> findByRequestId(String requestId);

    List<ExampleEntity> findByUserId(String userId);

    List<ExampleEntity> findByStatus(String status);

    long countByStatus(String status);
}

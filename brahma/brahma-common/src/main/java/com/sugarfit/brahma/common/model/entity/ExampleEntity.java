package com.sugarfit.brahma.common.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "examples", indexes = {
        @Index(name = "idx_request_id", columnList = "request_id"),
        @Index(name = "idx_user_id", columnList = "user_id"),
        @Index(name = "idx_status", columnList = "status")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExampleEntity extends BaseEntity {

    @Column(name = "user_id", nullable = false)
    private String userId;

    @Column(name = "value", nullable = false)
    private Integer value;

    @Column(name = "request_id", nullable = false, unique = true)
    private String requestId;

    @Column(name = "status", nullable = false)
    private String status;
}

package com.sugarfit.brahma.common.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExampleRequest {

    @NotBlank(message = "userId is required")
    private String userId;

    @NotNull(message = "value is required")
    private Integer value;
}

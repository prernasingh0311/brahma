package com.sugarfit.brahma.web.service;

import com.sugarfit.brahma.common.model.dto.request.ExampleRequest;
import com.sugarfit.brahma.common.model.dto.response.ExampleResponse;

import java.util.List;

public interface ExampleService {

    ExampleResponse process(ExampleRequest request);

    List<ExampleResponse> getByUserId(String userId);

    ExampleResponse getByRequestId(String requestId);
}

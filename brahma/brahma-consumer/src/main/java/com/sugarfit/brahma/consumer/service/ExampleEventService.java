package com.sugarfit.brahma.consumer.service;

import com.sugarfit.brahma.common.model.dto.request.ExampleRequest;

public interface ExampleEventService {

    void processEvent(ExampleRequest request);

    void processRawMessage(String message);
}

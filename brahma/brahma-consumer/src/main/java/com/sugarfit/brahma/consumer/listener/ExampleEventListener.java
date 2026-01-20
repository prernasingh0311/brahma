package com.sugarfit.brahma.consumer.listener;

import com.sugarfit.brahma.consumer.service.ExampleEventService;
import com.sugarfit.brahma.common.model.dto.request.ExampleRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class ExampleEventListener {

    private final ExampleEventService exampleEventService;

    @KafkaListener(
            topics = "${kafka.topics.example:example-topic}",
            groupId = "${kafka.consumer.group-id:brahma-consumer-group}",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void consumeExampleEvent(
            @Payload ExampleRequest request,
            @Header(KafkaHeaders.RECEIVED_PARTITION) int partition,
            @Header(KafkaHeaders.OFFSET) long offset,
            Acknowledgment acknowledgment) {
        
        log.info("Received example event - partition: {}, offset: {}, userId: {}", 
                partition, offset, request.getUserId());

        try {
            exampleEventService.processEvent(request);
            acknowledgment.acknowledge();
            log.info("Successfully processed example event for userId: {}", request.getUserId());
        } catch (Exception e) {
            log.error("Error processing example event for userId: {}", request.getUserId(), e);
            throw e;
        }
    }

    @KafkaListener(
            topics = "${kafka.topics.example-raw:example-raw-topic}",
            groupId = "${kafka.consumer.group-id:brahma-consumer-group}",
            containerFactory = "stringKafkaListenerContainerFactory"
    )
    public void consumeRawMessage(
            @Payload String message,
            @Header(KafkaHeaders.RECEIVED_PARTITION) int partition,
            @Header(KafkaHeaders.OFFSET) long offset,
            Acknowledgment acknowledgment) {
        
        log.info("Received raw message - partition: {}, offset: {}", partition, offset);
        log.debug("Message content: {}", message);

        try {
            exampleEventService.processRawMessage(message);
            acknowledgment.acknowledge();
            log.info("Successfully processed raw message");
        } catch (Exception e) {
            log.error("Error processing raw message", e);
            throw e;
        }
    }
}

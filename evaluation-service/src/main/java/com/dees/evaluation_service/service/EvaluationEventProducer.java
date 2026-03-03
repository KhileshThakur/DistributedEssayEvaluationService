package com.dees.evaluation_service.service;

import com.dees.evaluation_service.event.EssayEvaluatedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class EvaluationEventProducer {

    private final KafkaTemplate<String, EssayEvaluatedEvent> kafkaTemplate;

    public void publishEvaluatedEvent(EssayEvaluatedEvent event) {
        kafkaTemplate.send("essay-evaluated", event.getEssayId(), event);
        log.info("Published essay-evaluated event for essayId={}", event.getEssayId());
    }
}
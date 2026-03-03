package com.dees.result_service.service;

import com.dees.result_service.event.EssayFinalizedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class FinalEventProducer {

    private final KafkaTemplate<String, EssayFinalizedEvent> kafkaTemplate;

    public void publishFinalized(EssayFinalizedEvent event) {
        kafkaTemplate.send("essay-finalized", event.getEssayId(), event);
        log.info("Published essay-finalized event for essayId={}", event.getEssayId());
    }
}
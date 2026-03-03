package com.dees.submission_service.service;

import com.dees.submission_service.event.EssaySubmittedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class EssayEventProducer {
    private final KafkaTemplate<String, EssaySubmittedEvent> kafkaTemplate;

    public void publishEssaySubmitted(EssaySubmittedEvent event) {

        kafkaTemplate.send("essay-submitted", event.getEssayId(), event);

        log.info("Published essay-submitted event for essayId={}", event.getEssayId());
    }
}

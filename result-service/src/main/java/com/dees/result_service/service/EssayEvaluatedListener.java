package com.dees.result_service.service;

import com.dees.result_service.event.EssayEvaluatedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class EssayEvaluatedListener {

    private final ResultProcessingService service;

    @KafkaListener(topics = "essay-evaluated", groupId = "result-group")
    public void consume(EssayEvaluatedEvent event) {

        log.info("Received essay-evaluated for essayId={}", event.getEssayId());

        service.process(event);
    }
}
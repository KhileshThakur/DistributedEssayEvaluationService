package com.dees.evaluation_service.service;

import com.dees.evaluation_service.event.EssayEvaluatedEvent;
import com.dees.evaluation_service.event.EssaySubmittedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class EssaySubmissionListener {

    private final EvaluationService evaluationService;
    private final EvaluationEventProducer producer;

    @KafkaListener(topics = "essay-submitted", groupId = "evaluation-group")
    public void consume(EssaySubmittedEvent event) {

        log.info("Received essay-submitted event for essayId={}", event.getEssayId());

        EssayEvaluatedEvent evaluatedEvent = evaluationService.evaluate(event);

        producer.publishEvaluatedEvent(evaluatedEvent);
    }
}
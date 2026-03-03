package com.dees.result_service.service;

import com.dees.result_service.entity.EssayResult;
import com.dees.result_service.entity.ProcessedEvent;
import com.dees.result_service.event.EssayEvaluatedEvent;
import com.dees.result_service.event.EssayFinalizedEvent;
import com.dees.result_service.repository.EssayResultRepository;
import com.dees.result_service.repository.ProcessedEventRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class ResultProcessingService {

    private final ProcessedEventRepository processedRepo;
    private final EssayResultRepository repository;
    private final FinalEventProducer producer;

    @Transactional
    public void process(EssayEvaluatedEvent event) {

        // Business-level idempotency
        if (repository.findByEssayId(event.getEssayId()).isPresent()) {
            log.warn("Essay already exists: {}", event.getEssayId());
            return;
        }

        // Event-level idempotency
        if (processedRepo.existsById(event.getEventId())) {
            log.warn("Duplicate event detected: {}", event.getEventId());
            return;
        }

        EssayResult result = EssayResult.builder()
                .essayId(event.getEssayId())
                .studentId(event.getStudentId())
                .wordCount(event.getWordCount())
                .readabilityScore(event.getReadabilityScore())
                .plagiarismScore(event.getPlagiarismScore())
                .grade(event.getGrade())
                .evaluatedAt(LocalDateTime.now())
                .build();

        repository.save(result);

        processedRepo.save(
                ProcessedEvent.builder()
                        .eventId(event.getEventId())
                        .processedAt(LocalDateTime.now())
                        .build()
        );

        EssayFinalizedEvent finalizedEvent = EssayFinalizedEvent.builder()
                .essayId(event.getEssayId())
                .studentId(event.getStudentId())
                .grade(event.getGrade())
                .finalizedAt(LocalDateTime.now())
                .build();

        producer.publishFinalized(finalizedEvent);
    }
}
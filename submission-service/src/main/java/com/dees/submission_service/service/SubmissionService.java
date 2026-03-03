package com.dees.submission_service.service;

import com.dees.submission_service.dto.EssaySubmissionRequest;
import com.dees.submission_service.entity.Essay;
import com.dees.submission_service.event.EssaySubmittedEvent;
import com.dees.submission_service.repository.EssayRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SubmissionService {

    private final EssayRepository repository;
    private final EssayEventProducer eventProducer;

    @Transactional
    public void submitEssay(EssaySubmissionRequest request){
        if(repository.findByEssayId(request.getEssayId()).isPresent()){
            throw new RuntimeException("Essay with this ID already exists");
        }

        Essay essay = Essay.builder()
                .essayId(request.getEssayId())
                .studentId(request.getStudentId())
                .text(request.getText())
                .status("SUBMITTED")
                .createdAt(LocalDateTime.now())
                .build();

        repository.save(essay);

        EssaySubmittedEvent essayEvent = EssaySubmittedEvent.builder()
                .eventId(UUID.randomUUID().toString())
                .essayId(request.getEssayId())
                .studentId(request.getStudentId())
                .text(request.getText())
                .submittedAt(LocalDateTime.now())
                .build();

        eventProducer.publishEssaySubmitted(essayEvent);
    }
}

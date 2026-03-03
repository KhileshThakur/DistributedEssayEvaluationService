package com.dees.evaluation_service.service;

import com.dees.evaluation_service.event.EssayEvaluatedEvent;
import com.dees.evaluation_service.event.EssaySubmittedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class EvaluationService {

    public EssayEvaluatedEvent evaluate(EssaySubmittedEvent event) {

//        if (event.getText().contains("FAIL")) {
//            throw new RuntimeException("Forced failure for testing");
//        }

        String text = event.getText();

        int wordCount = text.split("\\s+").length;

        double readability = Math.min(100, wordCount * 1.5);

        double plagiarism = Math.random() * 30; // simple demo logic

        String grade;
        if (readability > 80 && plagiarism < 10) {
            grade = "A";
        } else if (readability > 60) {
            grade = "B";
        } else {
            grade = "C";
        }

        log.info("Evaluated essay {} → grade {}", event.getEssayId(), grade);

        return EssayEvaluatedEvent.builder()
                .eventId(event.getEventId())
                .essayId(event.getEssayId())
                .studentId(event.getStudentId())
                .wordCount(wordCount)
                .readabilityScore(readability)
                .plagiarismScore(plagiarism)
                .grade(grade)
                .build();
    }
}
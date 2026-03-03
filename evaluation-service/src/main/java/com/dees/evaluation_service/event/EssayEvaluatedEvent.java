package com.dees.evaluation_service.event;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EssayEvaluatedEvent {

    private String essayId;
    private String studentId;
    private int wordCount;
    private double readabilityScore;
    private double plagiarismScore;
    private String grade;

    private String eventId;
}
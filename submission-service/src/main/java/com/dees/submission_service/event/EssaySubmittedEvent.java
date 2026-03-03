package com.dees.submission_service.event;

import lombok.*;

import java.time.LocalDateTime;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EssaySubmittedEvent {


    private String essayId;
    private String studentId;
    private String text;
    private LocalDateTime submittedAt;

    private String eventId;
}

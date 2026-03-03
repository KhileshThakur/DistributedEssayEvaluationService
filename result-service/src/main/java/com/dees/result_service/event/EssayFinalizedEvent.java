package com.dees.result_service.event;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EssayFinalizedEvent {

    private String essayId;
    private String studentId;
    private String grade;
    private LocalDateTime finalizedAt;
}
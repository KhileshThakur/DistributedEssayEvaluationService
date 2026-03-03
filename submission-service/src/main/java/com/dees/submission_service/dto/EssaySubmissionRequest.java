package com.dees.submission_service.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EssaySubmissionRequest {

    @NotBlank
    private String essayId;

    @NotBlank
    private String studentId;

    @NotBlank
    private String text;
}

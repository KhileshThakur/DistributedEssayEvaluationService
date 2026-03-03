package com.dees.result_service.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "essay_results")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EssayResult {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true)
    private String essayId;

    @Column(nullable = false)
    private String studentId;

    private int wordCount;

    private double readabilityScore;

    private double plagiarismScore;

    private String grade;

    private LocalDateTime evaluatedAt;
}
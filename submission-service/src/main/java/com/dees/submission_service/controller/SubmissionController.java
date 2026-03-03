package com.dees.submission_service.controller;

import com.dees.submission_service.dto.EssaySubmissionRequest;
import com.dees.submission_service.service.SubmissionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/essays")
@RequiredArgsConstructor
public class SubmissionController {

    private final SubmissionService service;

    @PostMapping
    public ResponseEntity<String> submit(@Valid @RequestBody EssaySubmissionRequest request) {
        service.submitEssay(request);
        return ResponseEntity.ok("Essay stored successfully");
    }
}

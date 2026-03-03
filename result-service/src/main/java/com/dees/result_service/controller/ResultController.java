package com.dees.result_service.controller;

import com.dees.result_service.entity.EssayResult;
import com.dees.result_service.repository.EssayResultRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/results")
@RequiredArgsConstructor
public class ResultController {

    private final EssayResultRepository repository;

    @GetMapping("/{essayId}")
    public ResponseEntity<EssayResult> getResult(@PathVariable String essayId) {

        return repository.findByEssayId(essayId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/stats/count")
    public long totalResults() {
        return repository.count();
    }

    @GetMapping("/all")
    public List<EssayResult> getAll() {
        return repository.findAll();
    }
}
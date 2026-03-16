package com.flatirons.interviewmanagement.controller;

import com.flatirons.interviewmanagement.entity.Candidate;
import com.flatirons.interviewmanagement.repository.CandidateRepository;
import org.springframework.web.bind.annotation.*;
import com.flatirons.interviewmanagement.dto.CreateCandidateRequest;
import com.flatirons.interviewmanagement.service.CandidateService;
import org.springframework.http.ResponseEntity;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/candidates")
public class CandidateController {

    private final CandidateService candidateService;

    public CandidateController(CandidateService candidateService){
        this.candidateService = candidateService;
    }

    @PostMapping
    public ResponseEntity<Candidate> createCandidate(
            @Valid @RequestBody CreateCandidateRequest request) {
        return ResponseEntity.ok(candidateService.createCandidate(request));
    }

    @GetMapping
    public List<Candidate> getAllCandidates() {
        return candidateService.getAllCandidates();
    }
}
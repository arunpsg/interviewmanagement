package com.flatirons.interviewmanagement.controller;

import com.flatirons.interviewmanagement.entity.Interviewer;
import com.flatirons.interviewmanagement.repository.InterviewerRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/interviewers")
public class InterviewerController {

    private final InterviewerRepository interviewerRepository;

    public InterviewerController(InterviewerRepository interviewerRepository) {
        this.interviewerRepository = interviewerRepository;
    }

    @PostMapping
    public Interviewer create(@RequestBody Interviewer interviewer) {
        return interviewerRepository.save(interviewer);
    }

    @GetMapping
    public List<Interviewer> getAll() {
        return interviewerRepository.findAll();
    }
}
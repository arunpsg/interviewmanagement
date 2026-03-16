package com.flatirons.interviewmanagement.controller;

import com.flatirons.interviewmanagement.dto.ScheduleInterviewRequest;
import com.flatirons.interviewmanagement.service.InterviewService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.flatirons.interviewmanagement.entity.Interview;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.validation.annotation.Validated;
import jakarta.validation.Valid;

@Validated
@RestController
@RequestMapping("/api/interviews")
public class InterviewController {

    private final InterviewService interviewService;

    public InterviewController(InterviewService interviewService) {
        this.interviewService = interviewService;
    }

    @PostMapping("/schedule")
    public String scheduleInterview(@Valid @RequestBody ScheduleInterviewRequest request) {

        interviewService.scheduleInterview(request);

        return "Interview scheduled successfully";
    }

    @GetMapping("/search")
    public List<Interview> searchInterviews(
        @RequestParam(required = false) String firstName,
        @RequestParam(required = false) String lastName,
        @RequestParam(required = false)
        @Email(message = "Invalid email format")
        String email) {

        if(firstName == null && lastName == null && email == null){
            throw new IllegalArgumentException(
                "At least one search parameter (firstName, lastName, email) must be provided"
            );
        }

        return interviewService.searchInterviews(firstName, lastName, email);
    }
}
package com.flatirons.interviewmanagement.controller;

import com.flatirons.interviewmanagement.dto.FeedbackRequest;
import com.flatirons.interviewmanagement.service.FeedbackService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/feedback")
public class FeedbackController {

    private final FeedbackService feedbackService;

    public FeedbackController(FeedbackService feedbackService) {
        this.feedbackService = feedbackService;
    }

    @PostMapping
    public String submitFeedback(@RequestBody FeedbackRequest request) {
        feedbackService.submitFeedback(request);
        return "Feedback submitted successfully";
    }
}
package com.flatirons.interviewmanagement.service.impl;

import com.flatirons.interviewmanagement.dto.FeedbackRequest;
import com.flatirons.interviewmanagement.entity.*;
import com.flatirons.interviewmanagement.repository.*;
import com.flatirons.interviewmanagement.service.FeedbackService;
import com.flatirons.interviewmanagement.service.NotificationService;
import org.springframework.stereotype.Service;

@Service
public class FeedbackServiceImpl implements FeedbackService {

    private final FeedbackRepository feedbackRepository;
    private final InterviewRepository interviewRepository;
    private final InterviewerRepository interviewerRepository;
    private final NotificationService notificationService;

    public FeedbackServiceImpl(
            FeedbackRepository feedbackRepository,
            InterviewRepository interviewRepository,
            InterviewerRepository interviewerRepository,
            NotificationService notificationService) {

        this.feedbackRepository = feedbackRepository;
        this.interviewRepository = interviewRepository;
        this.interviewerRepository = interviewerRepository;
        this.notificationService = notificationService;
    }

    @Override
    public void submitFeedback(FeedbackRequest request) {

        Interview interview = interviewRepository.findById(request.getInterviewId())
                .orElseThrow(() -> new RuntimeException("Interview not found"));

        Interviewer interviewer = interviewerRepository.findById(request.getInterviewerId())
                .orElseThrow(() -> new RuntimeException("Interviewer not found"));

        Feedback feedback = new Feedback();
        feedback.setInterview(interview);
        feedback.setInterviewer(interviewer);
        feedback.setRating(request.getRating());
        feedback.setComments(request.getComments());
        feedback.setRecommendation(request.getRecommendation());

        feedbackRepository.save(feedback);

        // Trigger notification
        String email = interview.getCandidate().getEmail();
        notificationService.sendNotification(email);
    }
}
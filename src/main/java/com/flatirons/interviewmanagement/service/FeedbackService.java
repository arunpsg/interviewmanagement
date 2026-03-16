package com.flatirons.interviewmanagement.service;

import com.flatirons.interviewmanagement.dto.FeedbackRequest;

public interface FeedbackService {

    void submitFeedback(FeedbackRequest request);
}
package com.flatirons.interviewmanagement.service;

import com.flatirons.interviewmanagement.dto.ScheduleInterviewRequest;
import java.util.List;
import com.flatirons.interviewmanagement.entity.Interview;

public interface InterviewService {

    void scheduleInterview(ScheduleInterviewRequest request);

    List<Interview> searchInterviews(
        String firstName,
        String lastName,
        String email
    );
}
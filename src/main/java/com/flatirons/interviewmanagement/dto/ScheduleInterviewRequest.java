package com.flatirons.interviewmanagement.dto;

import com.flatirons.interviewmanagement.entity.enums.InterviewMode;
import java.time.LocalDateTime;
import java.util.List;
import jakarta.validation.constraints.*;

public class ScheduleInterviewRequest {

    @NotNull(message = "CandidateId is required")
    private Long candidateId;

    @NotEmpty(message = "At least one interviewer is required")
    private List<Long> interviewerIds;

    @NotNull(message = "Scheduled time is required")
    private LocalDateTime scheduledTime;

    @Min(value = 15, message = "Minimum interview duration is 15 minutes")
    @Max(value = 240, message = "Maximum interview duration is 240 minutes")
    private Integer durationMinutes;

    private InterviewMode mode;

    public Long getCandidateId() {
        return candidateId;
    }

    public List<Long> getInterviewerIds() {
        return interviewerIds;
    }

    public LocalDateTime getScheduledTime() {
        return scheduledTime;
    }

    public Integer getDurationMinutes() {
        return durationMinutes;
    }

    public InterviewMode getMode() {
        return mode;
    }
}
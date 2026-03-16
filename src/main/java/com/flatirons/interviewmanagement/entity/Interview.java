package com.flatirons.interviewmanagement.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.Set;
import com.flatirons.interviewmanagement.entity.*;
import com.flatirons.interviewmanagement.entity.enums.*;

@Entity
@Table(name="interviews")
public class Interview {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name="candidate_id")
    private Candidate candidate;

    @ManyToMany
    @JoinTable(
        name="interview_interviewers",
        joinColumns=@JoinColumn(name="interview_id"),
        inverseJoinColumns=@JoinColumn(name="interviewer_id")
    )
    private Set<Interviewer> interviewers;

    private LocalDateTime scheduledTime;

    private Integer durationMinutes;

    @Enumerated(EnumType.STRING)
    private InterviewStatus status;

    @Enumerated(EnumType.STRING)
    private InterviewMode mode;

    @Column(nullable = false)
    private LocalDateTime endTime;

    public void setCandidate(Candidate candidate) {
        this.candidate = candidate;
    }

    public Candidate getCandidate() {
        return candidate;
    }

    public void setInterviewers(Set<Interviewer> interviewers) {
        this.interviewers = interviewers;
    }

    public void setScheduledTime(LocalDateTime scheduledTime) {
        this.scheduledTime = scheduledTime;
    }

    public void setStatus(InterviewStatus status) {
        this.status = status;
    }

    public InterviewStatus getInterviewStatus(){
        return this.status;
    }

    public void setDurationMinutes(Integer durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public void setMode(InterviewMode mode) {
        this.mode = mode;
    }

    public InterviewMode getMode(){
        return this.mode;
    }

    public void setEndTime(LocalDateTime endTime){
        this.endTime = endTime;
    }

    public LocalDateTime getEndTime(){
        return this.endTime;
    }
}
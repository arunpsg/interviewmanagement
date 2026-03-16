package com.flatirons.interviewmanagement.service.impl;

import com.flatirons.interviewmanagement.repository.*;
import com.flatirons.interviewmanagement.service.InterviewService;
import com.flatirons.interviewmanagement.dto.ScheduleInterviewRequest;
import com.flatirons.interviewmanagement.exception.*;
import com.flatirons.interviewmanagement.entity.*;
import com.flatirons.interviewmanagement.entity.enums.*;
import com.flatirons.interviewmanagement.entity.Interview;
import static com.flatirons.interviewmanagement.repository.specification.InterviewSpecification.*;
import java.time.LocalDateTime;
import java.util.Set;
import java.util.HashSet;
import java.util.List;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
public class InterviewServiceImpl implements InterviewService {

    private final InterviewRepository interviewRepository;
    private final CandidateRepository candidateRepository;
    private final InterviewerRepository interviewerRepository;

    public InterviewServiceImpl(
            InterviewRepository interviewRepository,
            CandidateRepository candidateRepository,
            InterviewerRepository interviewerRepository) {

        this.interviewRepository = interviewRepository;
        this.candidateRepository = candidateRepository;
        this.interviewerRepository = interviewerRepository;
    }

    @Transactional
    @Override
    public void scheduleInterview(ScheduleInterviewRequest request) {

        // 1. Validate candidate
        Candidate candidate = candidateRepository
                .findById(request.getCandidateId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Candidate not found"));

        // 2. Fetch interviewers
        Set<Interviewer> interviewers =
                new HashSet<>(interviewerRepository
                        .findAllById(request.getInterviewerIds()));

        if (interviewers.isEmpty()) {
            throw new IllegalArgumentException("No interviewers provided");
        }

        // 3. Detect schedule conflicts
        LocalDateTime startTime = request.getScheduledTime();
        LocalDateTime endTime = startTime.plusMinutes(request.getDurationMinutes());

        for (Interviewer interviewer : interviewers) {

            boolean conflictExists =
                    interviewRepository.existsConflictingInterview(interviewer.getId(), startTime, endTime);

            if (conflictExists) {
                throw new InterviewConflictException(
                        "Interviewer " + interviewer.getId() +
                        " already has an interview scheduled during this time."
                );
            }
        }

        // 4. Create Interview entity
        Interview interview = new Interview();

        interview.setCandidate(candidate);
        interview.setInterviewers(interviewers);
        interview.setScheduledTime(startTime);
        interview.setDurationMinutes(request.getDurationMinutes());
        interview.setEndTime(endTime);
        interview.setStatus(InterviewStatus.SCHEDULED);
        interview.setMode(request.getMode());

        // 5. Persist interview

        interviewRepository.save(interview);
    }

    @Override
    public List<Interview> searchInterviews(
            String firstName,
            String lastName,
            String email) {

        Specification spec = Specification
                .where(candidateFirstName(firstName))
                .and(candidateLastName(lastName))
                .and(candidateEmail(email));

        return interviewRepository.findAll(spec);
    }
}
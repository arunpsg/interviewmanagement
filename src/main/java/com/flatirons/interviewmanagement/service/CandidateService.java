package com.flatirons.interviewmanagement.service;

import com.flatirons.interviewmanagement.dto.CreateCandidateRequest;
import com.flatirons.interviewmanagement.entity.Candidate;
import java.util.List;

public interface CandidateService {

    Candidate createCandidate(CreateCandidateRequest request);

    List<Candidate> getAllCandidates();
}
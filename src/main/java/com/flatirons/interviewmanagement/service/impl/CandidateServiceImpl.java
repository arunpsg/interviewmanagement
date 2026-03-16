package com.flatirons.interviewmanagement.service.impl;

import com.flatirons.interviewmanagement.dto.CreateCandidateRequest;
import com.flatirons.interviewmanagement.entity.Candidate;
import com.flatirons.interviewmanagement.repository.CandidateRepository;
import com.flatirons.interviewmanagement.service.CandidateService;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CandidateServiceImpl implements CandidateService {

    private final CandidateRepository candidateRepository;

    public CandidateServiceImpl(CandidateRepository candidateRepository){
        this.candidateRepository = candidateRepository;
    }

    @Override
    public Candidate createCandidate(CreateCandidateRequest request){

        Candidate candidate = new Candidate();
        candidate.setFirstName(request.getFirstName());
        candidate.setLastName(request.getLastName());
        candidate.setEmail(request.getEmail());
        candidate.setPhone(request.getPhone());
        candidate.setSkills(request.getSkills());

        return candidateRepository.save(candidate);
    }

    @Override
    public List<Candidate> getAllCandidates() {
        return candidateRepository.findAll();
    }
}
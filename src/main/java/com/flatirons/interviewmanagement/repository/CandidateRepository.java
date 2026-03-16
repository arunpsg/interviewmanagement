package com.flatirons.interviewmanagement.repository;

import com.flatirons.interviewmanagement.entity.Candidate;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CandidateRepository extends JpaRepository<Candidate, Long> {

}
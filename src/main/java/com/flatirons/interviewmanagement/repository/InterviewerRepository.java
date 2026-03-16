package com.flatirons.interviewmanagement.repository;

import com.flatirons.interviewmanagement.entity.Interviewer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InterviewerRepository extends JpaRepository<Interviewer,Long> {
}

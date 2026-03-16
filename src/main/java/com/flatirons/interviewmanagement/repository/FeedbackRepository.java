package com.flatirons.interviewmanagement.repository;

import com.flatirons.interviewmanagement.entity.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
}
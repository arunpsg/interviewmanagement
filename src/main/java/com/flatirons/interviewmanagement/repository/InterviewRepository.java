package com.flatirons.interviewmanagement.repository;

import com.flatirons.interviewmanagement.entity.Interview;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;

public interface InterviewRepository
        extends JpaRepository<Interview, Long>,
                JpaSpecificationExecutor<Interview> {

        @Query("""
        SELECT COUNT(i) > 0
        FROM Interview i
        JOIN i.interviewers iv
        WHERE iv.id = :interviewerId
        AND (:startTime < i.endTime AND :endTime > i.scheduledTime)
        """)
        boolean existsConflictingInterview(
                Long interviewerId,
                LocalDateTime startTime,
                LocalDateTime endTime
        );
}
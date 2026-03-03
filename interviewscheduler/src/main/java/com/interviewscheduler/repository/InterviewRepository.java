package com.interviewscheduler.repository;

import com.interviewscheduler.entity.Interview;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;

@Repository
public interface InterviewRepository extends JpaRepository<Interview,Long> {

    boolean existsByInterviewDateAndStartTime(

            LocalDate interviewDate,
            LocalTime startTime
    );
}

package com.interviewscheduler.dto;

import java.time.LocalDate;
import java.time.LocalTime;


public class InterviewDto {

    private  String candidateEmail;
    private LocalDate interviewDate;
    private LocalTime startTime;
    private LocalTime endTime;

    public InterviewDto() {
    }

    public InterviewDto(String candidateEmail, LocalDate interviewDate, LocalTime startTime, LocalTime endTime) {
        this.candidateEmail = candidateEmail;
        this.interviewDate = interviewDate;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public String getCandidateEmail() {
        return candidateEmail;
    }

    public void setCandidateEmail(String candidateEmail) {
        this.candidateEmail = candidateEmail;
    }

    public LocalDate getInterviewDate() {
        return interviewDate;
    }

    public void setInterviewDate(LocalDate interviewDate) {
        this.interviewDate = interviewDate;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }
}

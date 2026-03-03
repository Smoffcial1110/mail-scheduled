package com.interviewscheduler.service;

import com.interviewscheduler.dto.InterviewDto;
import com.interviewscheduler.entity.Interview;
import com.interviewscheduler.payload.ApiResponse;
import com.interviewscheduler.repository.InterviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.InitBinder;

@Service
public class InterviewService {

    @Autowired
    private InterviewRepository repo;

    @Autowired
    private EmailService emailService;

    public ApiResponse<String> scheduleInterview(InterviewDto dto){

        boolean exist=repo.existsByInterviewDateAndStartTime(
                dto.getInterviewDate(),
                dto.getStartTime()
        );

        if(exist){
            emailService.sendEmail(
                    dto.getCandidateEmail(),
                    "Interview Slot Busy",
                    "Sorry, this time slot is already booked."
            );

        }else {

            Interview interview = new Interview();

            interview.setCandidateEmail(dto.getCandidateEmail());

            interview.setInterviewDate(dto.getInterviewDate());

            interview.setStartTime(dto.getStartTime());

            interview.setEndTime(dto.getEndTime());

            interview.setStatus("SCHEDULED");

            repo.save(interview);

            emailService.sendEmail(
                    dto.getCandidateEmail(),
                    "Interview Scheduled",
                    "Your interview is scheduled at " + dto.getStartTime()
            );
        }
        return new ApiResponse<String>(
                "Success",
                "Interview Scheduled ho gaya hai Successfully Khadoos padhayi kar and han GPT and AI ka use mat karna \\uD83D\\uDE1C", // 😉 Winking smile
                "zopun ghe khadoos ata"
        );    }
}

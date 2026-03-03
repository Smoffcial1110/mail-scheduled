    package com.interviewscheduler.controller;

    import com.interviewscheduler.dto.InterviewDto;
    import com.interviewscheduler.payload.ApiResponse;
    import com.interviewscheduler.service.InterviewService;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.http.ResponseEntity;
    import org.springframework.validation.annotation.Validated;
    import org.springframework.web.bind.annotation.PostMapping;
    import org.springframework.web.bind.annotation.RequestBody;
    import org.springframework.web.bind.annotation.RequestMapping;
    import org.springframework.web.bind.annotation.RestController;

    @RestController
    @RequestMapping("/interview")
    public class InterviewController {

        @Autowired
        private InterviewService service;

        @PostMapping("/schedule")
        public ResponseEntity<ApiResponse<String>> schedule(@Validated @RequestBody InterviewDto dto){

          ApiResponse<String> apiResponse = service.scheduleInterview(dto);

            return ResponseEntity.ok(apiResponse);
        }


    }
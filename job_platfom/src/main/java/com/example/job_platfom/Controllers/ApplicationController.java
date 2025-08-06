package com.example.job_platfom.Controllers;

import com.example.job_platfom.DTO.ApplicationRequestDTO;
import com.example.job_platfom.DTO.ApplicationResponseDTO;
import com.example.job_platfom.DTO.ApplicationStatusUpdateDTO;
import com.example.job_platfom.Services.ApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/applications")
public class ApplicationController {
    @Autowired
    private ApplicationService applicationService;

    @PostMapping("/apply")
    public ResponseEntity<String> applyJob(@RequestBody ApplicationRequestDTO applicationRequestDTO) {
        applicationService.applyJob(applicationRequestDTO);
        return ResponseEntity.ok("Application submitted successfully");
    }

    @GetMapping("/applicant/{applicantEmail}")
    public List<ApplicationResponseDTO> getApplicationsByApplicantEmail(@PathVariable String applicantEmail) {
        return applicationService.getApplicationsByApplicantEmail(applicantEmail);
    }
    @GetMapping("/jobpost/{jobPostId}")
    public List<ApplicationResponseDTO> getApplicationsByJobPostId(@PathVariable Long jobPostId) {
        return applicationService.getApplicationsByJobPostId(jobPostId);
    }
    @PutMapping("/status")
    public ResponseEntity<String> updateApplicationStatus(@RequestBody ApplicationStatusUpdateDTO applicationStatusUpdateDTO) {
        applicationService.updateApplicationStatus(applicationStatusUpdateDTO);
        return ResponseEntity.ok("Application status updated successfully");
    }

}

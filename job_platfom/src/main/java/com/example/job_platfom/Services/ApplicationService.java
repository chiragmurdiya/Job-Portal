package com.example.job_platfom.Services;

import com.example.job_platfom.DTO.ApplicationRequestDTO;
import com.example.job_platfom.DTO.ApplicationResponseDTO;
import com.example.job_platfom.DTO.ApplicationStatusUpdateDTO;
import com.example.job_platfom.Entity.Application;
import com.example.job_platfom.Repositories.ApplicationREpo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ApplicationService {

    @Autowired
    private ApplicationREpo applicationREpo;

    public void applyJob(ApplicationRequestDTO applicationRequestDTO) {
        Application application = Application.builder()
                .jobPostId(applicationRequestDTO.getJobPostId())
                .applicantEmail(applicationRequestDTO.getApplicantEmail())
                .resumeUrl(applicationRequestDTO.getResumeUrl())
                .coverLetter(applicationRequestDTO.getCoverLetter())
                .build();

        applicationREpo.save(application);
    }

    public List<ApplicationResponseDTO> getApplicationsByApplicantEmail(String applicantEmail) {
        List<Application> applications = applicationREpo.findByApplicantEmail(applicantEmail);
        if (applications.isEmpty()) {
            throw new RuntimeException("No applications found for applicant email: " + applicantEmail);
        }
        return applications.stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    public List<ApplicationResponseDTO> getApplicationsByJobPostId(Long jobPostId) {
        List<Application> applications = applicationREpo.findByJobPostId(jobPostId);
        if (applications.isEmpty()) {
            throw new RuntimeException("No applications found for job post id: " + jobPostId);
        }
        return applications.stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    private ApplicationResponseDTO mapToDTO(Application application) {
        return ApplicationResponseDTO.builder()
                .id(application.getId())
                .jobPostId(application.getJobPostId())
                .applicantEmail(application.getApplicantEmail())
                .resumeUrl(application.getResumeUrl())
                .coverLetter(application.getCoverLetter())
                .status(application.getStatus())
                .build();
    }

    public void updateApplicationStatus(ApplicationStatusUpdateDTO applicationStatusUpdateDTO) {
        Application application = applicationREpo.findById(applicationStatusUpdateDTO.getApplicationId())
                .orElseThrow(() -> new RuntimeException("Application not found with id: " + applicationStatusUpdateDTO.getApplicationId()));
        application.setStatus(applicationStatusUpdateDTO.getStatus());
        applicationREpo.save(application);
    }
}

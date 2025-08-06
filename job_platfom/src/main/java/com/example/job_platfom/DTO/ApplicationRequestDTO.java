package com.example.job_platfom.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ApplicationRequestDTO {
    private Long jobPostId;
    private String applicantEmail;
    private String resumeUrl;
    private String coverLetter;
    // Status is not included here as it will be set by the system

}

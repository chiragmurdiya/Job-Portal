package com.example.job_platfom.DTO;

import com.example.job_platfom.Enum.Status;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ApplicationResponseDTO {
    private Long id;
    private Long jobPostId;
    private String applicantEmail;
    private String resumeUrl;
    private String coverLetter;
    private Status status; // Assuming status is a string representation of the enum
}

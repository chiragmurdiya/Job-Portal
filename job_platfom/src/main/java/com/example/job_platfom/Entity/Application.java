package com.example.job_platfom.Entity;

import com.example.job_platfom.Enum.Status;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Application {
    private Long id;
    private Long jobPostId;
    private String applicantEmail;
    private String resumeUrl;
    private String coverLetter;
    private Status status; // e.g., "Pending", "Accepted", "Rejected"
}

package com.example.job_platfom.Entity;

import com.example.job_platfom.Enum.JobType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class JobPost {
    @Id
    @jakarta.persistence.GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;
    private String jobTitle;
    private String jobDescription;
    private String companyName;
    private String jobLocation; // e.g., "New York, NY"
    private JobType jobType; // e.g., "Full-time", "Part-time", "Contract"
    private String recruiterEmail ;// e.g., "50,000 - 70,000"
    private LocalDate postedDate; // e.g., "Bachelor's degree in Computer Science"
    private LocalDate applicationDeadline; // e.g., "2023-12-31"
}

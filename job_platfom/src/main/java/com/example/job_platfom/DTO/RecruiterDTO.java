package com.example.job_platfom.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RecruiterDTO {
    private Long id; // Unique identifier for the recruiter
    private String recruiterName; // Name of the recruiter
    private String recruiterEmail;
    private String recruiterPhone;
    private String companyName; // Name of the company the recruiter represents
    private String designation;// URL of the company's website

}

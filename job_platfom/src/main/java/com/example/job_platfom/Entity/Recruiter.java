package com.example.job_platfom.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Recruiter {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Unique identifier for the recruiter
    private String recruiterName; // Name of the recruiter
    private String recruiterEmail;
    private String recruiterPhone;
    private String companyName; // Name of the company the recruiter represents
    private String designation;// URL of the company's website
}

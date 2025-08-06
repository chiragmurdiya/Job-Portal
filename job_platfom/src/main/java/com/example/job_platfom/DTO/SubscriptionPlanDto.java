package com.example.job_platfom.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SubscriptionPlanDto {
    private Long id;
    private String name;

    private int maxJobPosts; // Maximum number of job posts allowed
    private int maxProfiles; // Maximum number of profiles allowed
    private int validityPeriodDays; // Validity period in days
    private double price; // Price of the subscription plan
}

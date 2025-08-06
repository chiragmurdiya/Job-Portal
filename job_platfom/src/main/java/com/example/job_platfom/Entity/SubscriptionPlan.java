package com.example.job_platfom.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SubscriptionPlan {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;
    private String name;

    private int maxJobPosts; // Maximum number of job posts allowed
    private int maxProfiles; // Maximum number of profiles allowed
    private int validityPeriodDays; // Validity period in days
    private double price; // Price of the subscription plan
}

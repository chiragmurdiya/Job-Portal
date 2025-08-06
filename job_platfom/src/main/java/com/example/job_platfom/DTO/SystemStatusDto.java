package com.example.job_platfom.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SystemStatusDto {
    private int totalUsers;
    private int totalEmployee;
    private int totalRecruiters;
    private int totalApplications;
    private int totalJobPosts;

}

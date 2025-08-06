package com.example.job_platfom.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DashBoardDTO {
    private int totalUsers;
    private int totalEmployee;
    private int totalRecruiters;
    private int totalApplications;
    private int totalJobPosts;
    private int totalShortlisted;
    private int totalRejected;
    private int totalApplied;
}

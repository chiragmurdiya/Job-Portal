package com.example.job_platfom.Services;

import com.example.job_platfom.DTO.ApplicationTrackDTO;
import com.example.job_platfom.DTO.DashBoardDTO;
import lombok.Builder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@Builder
public class AnalyticService {
    public DashBoardDTO getSummary(){
        DashBoardDTO dashBoardDTO = DashBoardDTO.builder()
                .totalApplications(5000)
                .totalEmployee(1000)
                .totalRecruiters(500)
                .totalJobPosts(400)
                .build();
        return dashBoardDTO;

    }
    public List<ApplicationTrackDTO>  getWeeklyApplicationTrack(){
        List<ApplicationTrackDTO> trackers = new ArrayList<>();
        for(int i = 0; i < 7; i++) {
            trackers.add(ApplicationTrackDTO.builder().
                    applicationDate(LocalDate.now().minusDays(1).toString())
                    .applications(50 + (long) Math.random() * 100).build());
        }

        return trackers;

    }
}

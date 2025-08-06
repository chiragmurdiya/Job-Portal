package com.example.job_platfom.Controllers;

import com.example.job_platfom.DTO.ApplicationTrackDTO;
import com.example.job_platfom.DTO.DashBoardDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
public class AnalyticController {
    @Autowired
    private com.example.job_platfom.Services.AnalyticService analyticService;

    @GetMapping("/summary")
    public ResponseEntity<DashBoardDTO> getDashboardSummary() {

        return ResponseEntity.ok(analyticService.getSummary());
    }

    @GetMapping("/applications/weekly")
    public ResponseEntity<List<ApplicationTrackDTO>> getWeeklyApplications() {
        return ResponseEntity.ok(analyticService.getWeeklyApplicationTrack());
    }
}

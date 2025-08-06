package com.example.job_platfom.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApplicationTrackDTO {
    private String  applicationDate; // Date when the application was submitted
    private long applications;

}

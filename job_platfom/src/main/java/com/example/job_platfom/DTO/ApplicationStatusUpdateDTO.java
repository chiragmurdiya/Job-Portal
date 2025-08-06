package com.example.job_platfom.DTO;

import com.example.job_platfom.Enum.Status;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class ApplicationStatusUpdateDTO {

    private Long applicationId; // ID of the application to update
    private Status status; // New status of the application (e.g., "ACCEPTED", "REJECTED", "PENDING")

}

package com.example.job_platfom.DTO;

import com.example.job_platfom.Enum.Role;
import jakarta.annotation.security.DenyAll;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AdminDTO {
    private Long id;
    private String email;
    private Role role;
    private boolean active;
}

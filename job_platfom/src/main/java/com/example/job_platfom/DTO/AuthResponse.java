package com.example.job_platfom.DTO;

import com.example.job_platfom.Enum.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AuthResponse {
   private String token;
    private Role role; // e.g., "admin", "user"
    private String message;
}

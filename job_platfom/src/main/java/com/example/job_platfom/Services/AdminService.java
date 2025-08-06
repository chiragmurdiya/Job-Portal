package com.example.job_platfom.Services;

import com.example.job_platfom.DTO.AdminDTO;
import com.example.job_platfom.DTO.SystemStatusDto;
import com.example.job_platfom.DTO.UserStatusDto;
import com.example.job_platfom.Entity.Admin;
import com.example.job_platfom.Enum.Role;
import com.example.job_platfom.Repositories.AdminRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service

public class AdminService {
    @Autowired
    private AdminRepo adminRepo;

    public List<AdminDTO> getAllUsers() {
        return adminRepo.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }
    public List<AdminDTO> getAdminsByRole(Role role) {
        return adminRepo.findByRole(role).stream().map(this::toDto).collect(Collectors.toList());
    }
    public AdminDTO updateUserStatus(UserStatusDto userStatusDto) {
        var admin = adminRepo.findById(userStatusDto.getUserId())
                .orElseThrow(() -> new RuntimeException("Admin not found with id: " + userStatusDto.getUserId()));
        admin.setActive(userStatusDto.isActive());
        adminRepo.save(admin);
        return toDto(admin);

    }
    public SystemStatusDto getSystemStatus() {
        int totalEmployee = (int) adminRepo.count();
        int totalRecruiter = (int) adminRepo.count();
        int totalUsers = (int) adminRepo.count();
        int totalApplications = (int) adminRepo.count();
        int totalJobPosts = (int) adminRepo.count();

        return SystemStatusDto.builder()
                .totalUsers(totalUsers)
                .totalEmployee(totalEmployee)
                .totalRecruiters(totalRecruiter)
                .totalApplications(totalApplications)
                .totalJobPosts(totalJobPosts)
                .build();
    }
    private AdminDTO toDto(Admin admin) {
        return AdminDTO.builder()
                .id(admin.getId())
                .email(admin.getEmail())
                .role(admin.getRole())
                .active(admin.isActive())
                .build();
    }
}

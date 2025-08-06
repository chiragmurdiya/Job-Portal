package com.example.job_platfom.Controllers;

import com.example.job_platfom.DTO.AdminDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    @Autowired
    private com.example.job_platfom.Services.AdminService adminService;

    @GetMapping("/users")
    public ResponseEntity<List<AdminDTO>> getAllAdmins() {
        List<AdminDTO> admins = adminService.getAllUsers();
        return ResponseEntity.ok(admins);
    }
    @GetMapping("/users/role")
    public ResponseEntity<List<AdminDTO>> getAdminsByRole(@RequestParam com.example.job_platfom.Enum.Role role) {
        List<AdminDTO> admins = adminService.getAdminsByRole(role);
        return ResponseEntity.ok(admins);
    }
    @GetMapping("/system-status")
    public ResponseEntity<com.example.job_platfom.DTO.SystemStatusDto> getSystemStatus() {
        com.example.job_platfom.DTO.SystemStatusDto systemStatus = adminService.getSystemStatus();
        return ResponseEntity.ok(systemStatus);
    }
    @GetMapping("/user-status")
    public ResponseEntity<AdminDTO> updateUserStatus(@RequestBody com.example.job_platfom.DTO.UserStatusDto userStatusDto) {
        AdminDTO updatedAdmin = adminService.updateUserStatus(userStatusDto);
        return ResponseEntity.ok(updatedAdmin);
    }

}

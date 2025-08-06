package com.example.job_platfom.Services;

import com.example.job_platfom.DTO.AuditLogDTO;
import com.example.job_platfom.Entity.AuditLog;
import com.example.job_platfom.Repositories.AuditLogRepo;
import org.hibernate.annotations.SecondaryRow;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AuditLogService {
    @Autowired
    private AuditLogRepo auditLogRepo;
    public String logAction(AuditLogDTO dto){
        AuditLog auditLog = AuditLog.builder()
                .action(dto.getAction())
                .id(dto.getId())
                .timestamp(dto.getTimestamp())
                .module(dto.getModule())
                .actor(dto.getActor())
                .target(dto.getTarget())
                .build();
        auditLogRepo.save(auditLog);
        return "Action logged successfully";
    }
    public List<AuditLogDTO> getLogByModule(String module){
        return auditLogRepo.getLogByModule(module).stream().map(this::mapToDto).collect(Collectors.toList());

    }
    public List<AuditLogDTO> getLogByActor(String actor){
        return auditLogRepo.findByActor(actor).stream().map(this::mapToDto).collect(Collectors.toList());
    }
    private AuditLogDTO mapToDto(AuditLog auditLog) {
        return AuditLogDTO.builder()
                .id(auditLog.getId())
                .action(auditLog.getAction())
                .timestamp(auditLog.getTimestamp())
                .module(auditLog.getModule())
                .actor(auditLog.getActor())
                .target(auditLog.getTarget())
                .build();
    }
}

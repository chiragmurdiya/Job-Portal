package com.example.job_platfom.Controllers;

import com.example.job_platfom.DTO.AuditLogDTO;
import com.example.job_platfom.Services.AuditLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/audit-log")
public class AuditLogController {
    @Autowired
    private AuditLogService auditLogService;

    @PostMapping
    public ResponseEntity<String> getLogAction(@RequestBody com.example.job_platfom.DTO.AuditLogDTO dto){
            return ResponseEntity.ok(auditLogService.logAction(dto));

    }
    @GetMapping("/module")
    public ResponseEntity<List<AuditLogDTO>> getLogByModule(@RequestBody String module) {
        return ResponseEntity.ok(auditLogService.getLogByModule(module));
    }
    @GetMapping("/actor")
    public ResponseEntity<List<AuditLogDTO>>getLogByActor(@RequestBody String actor) {
        return ResponseEntity.ok(auditLogService.getLogByActor(actor));
    }
}

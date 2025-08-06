package com.example.job_platfom.Repositories;

import com.example.job_platfom.Entity.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuditLogRepo extends JpaRepository<AuditLog,Long> {

    List<AuditLog> getLogByModule(String module);
    List<AuditLog> findByActor(String actor);
}

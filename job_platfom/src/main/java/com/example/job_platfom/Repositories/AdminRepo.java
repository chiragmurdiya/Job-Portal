package com.example.job_platfom.Repositories;

import com.example.job_platfom.Entity.Admin;
import com.example.job_platfom.Enum.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AdminRepo extends JpaRepository<Admin,Long> {

    List<Admin> findByRole(Role role);
    Optional<Admin> findById(Long id);

}

package com.example.job_platfom.Repositories;

import com.example.job_platfom.Entity.Recruiter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RecruiterRepo extends JpaRepository<Recruiter,Long> {
    Optional<Recruiter> findByEmail(String recruiterEmail);
}

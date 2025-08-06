package com.example.job_platfom.Repositories;

import com.example.job_platfom.Entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ApplicationREpo extends JpaRepository<Application,Long> {
    List<Application> findByJobPostId(Long jobPostId);
    List<Application> findByApplicantEmail(String applicantEmail);
    Application findByApplicationId(Long id);

}
